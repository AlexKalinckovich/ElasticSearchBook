package com.example.ElasticSearchBook.validator.business;

import com.example.ElasticSearchBook.exception.customExceptions.BusinessValidationException;
import com.example.ElasticSearchBook.validator.ValidationArgs;
import com.example.ElasticSearchBook.validator.annotation.GlobalValidationRule;
import com.example.ElasticSearchBook.validator.ValidationResult;
import com.example.ElasticSearchBook.validator.annotation.ValidationRule;
import com.example.ElasticSearchBook.validator.ValidationStep;
import lombok.NonNull;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import reactor.core.publisher.Flux;

import java.util.Comparator;

@Component
public class ValidationRegistry {

    private final Map<Class<?>, List<ValidationStep<?>>> pipelineCache = new HashMap<>();
    private final List<ValidationStep<?>> globalPipeline;

    public ValidationRegistry(final ApplicationContext context) {
        this.globalPipeline = context.getBeansWithAnnotation(GlobalValidationRule.class).values().stream()
                .map(this::ensureGlobalCompliance)
                .map((final ValidationStep<?> step) -> new StepWrapper(step, getGlobalAnnotation(step).priority()))
                .sorted(Comparator.comparingInt(StepWrapper::priority))
                .map(StepWrapper::step)
                .collect(Collectors.toList());

        final Map<Class<?>, List<StepWrapper>> specificStepsMap =
                context.getBeansWithAnnotation(ValidationRule.class).values().stream()
                .map(this::ensureSpecificCompliance)
                .map((final ValidationStep<?> step) -> {
                    final ValidationRule rule = getSpecificAnnotation(step);
                    return new StepConfig(step, rule.priority(), rule.target());
                })
                .collect(Collectors.groupingBy(StepConfig::targetClass,
                        Collectors.mapping(
                                (final StepConfig config) -> new StepWrapper(config.step, config.priority),
                                Collectors.toList()
                        )));

        specificStepsMap.forEach((final Class<?> targetClass, final List<StepWrapper> specificSteps) -> {
            final List<StepWrapper> merged = this.globalPipeline.stream()
                    .map((final ValidationStep<?> step) -> new StepWrapper(step, getGlobalAnnotation(step).priority()))
                    .collect(Collectors.toList());

            merged.addAll(specificSteps);

            final List<ValidationStep<?>> sortedPipeline = merged.stream()
                    .sorted(Comparator.comparingInt(StepWrapper::priority))
                    .map(StepWrapper::step)
                    .collect(Collectors.toList());

            pipelineCache.put(targetClass, sortedPipeline);
        });
    }

    public <T> Mono<T> validate(final @NonNull T request, final @NonNull ValidationArgs args) {
        final List<ValidationStep<?>> pipeline = pipelineCache.getOrDefault(request.getClass(), globalPipeline);

        if (pipeline.isEmpty()) {
            return Mono.just(request);
        }

        return Flux.fromIterable(pipeline)
                .concatMap((final ValidationStep<?> step) -> invokeStep(step, request, args))
                .reduce(ValidationResult.ok(), ValidationResult::merge)
                .flatMap((final ValidationResult result) -> {
                    if (result.isValid()) {
                        return Mono.just(request);
                    }
                    return Mono.error(new BusinessValidationException(result.errors()));
                });
    }

    public <T> Mono<T> validate(final @NonNull T request) {
        return validate(request, ValidationArgs.empty());
    }

    @SuppressWarnings("unchecked")
    private <T> Mono<ValidationResult> invokeStep(final ValidationStep<?> step, final T request, final ValidationArgs args) {
        return ((ValidationStep<T>) step).validate(request, args);
    }

    private ValidationStep<?> ensureGlobalCompliance(final @NonNull Object bean) {
        if (!(bean instanceof ValidationStep)) {
            throw new IllegalStateException("Class " + bean.getClass().getName() + " is annotated with @GlobalValidationRule but does not implement ValidationStep interface.");
        }
        return (ValidationStep<?>) bean;
    }

    private ValidationStep<?> ensureSpecificCompliance(final @NonNull Object bean) {
        if (!(bean instanceof ValidationStep)) {
            throw new IllegalStateException("Class " + bean.getClass().getName() + " is annotated with @ValidationRule but does not implement ValidationStep interface.");
        }
        return (ValidationStep<?>) bean;
    }

    private GlobalValidationRule getGlobalAnnotation(final @NonNull Object bean) {
        GlobalValidationRule ann = bean.getClass().getAnnotation(GlobalValidationRule.class);
        if (ann == null) {
            ann = bean.getClass().getSuperclass().getAnnotation(GlobalValidationRule.class);
        }
        return ann;
    }

    private ValidationRule getSpecificAnnotation(final @NonNull Object bean) {
        ValidationRule ann = bean.getClass().getAnnotation(ValidationRule.class);
        if (ann == null) {
            ann = bean.getClass().getSuperclass().getAnnotation(ValidationRule.class);
        }
        return ann;
    }

    private record StepWrapper(ValidationStep<?> step, int priority) {}
    private record StepConfig(ValidationStep<?> step, int priority, Class<?> targetClass) {}
}