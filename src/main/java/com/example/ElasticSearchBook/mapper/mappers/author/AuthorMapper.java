package com.example.ElasticSearchBook.mapper.mappers.author;

import com.example.ElasticSearchBook.mapper.dto.author.AuthorDto;
import com.example.ElasticSearchBook.mapper.formatter.string.StringFormatters;
import com.example.ElasticSearchBook.mapper.formatter.title.TitleFormatter;
import com.example.ElasticSearchBook.model.entity.Author;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", uses = {StringFormatters.class})
public interface AuthorMapper {

    @Mapping(target = "fullName", source = "fullName", qualifiedBy = TitleFormatter.class)
    AuthorDto.Response toResponse(final Author entity);

    @Mapping(target = "id", ignore = true)
    Author toEntity(final AuthorDto.CreateRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(final AuthorDto.UpdateRequest dto, @MappingTarget final Author entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patchEntityFromDto(final AuthorDto.PatchRequest dto, @MappingTarget final Author entity);
}