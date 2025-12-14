package com.example.ElasticSearchBook.mapper.formatter.string;

import com.example.ElasticSearchBook.mapper.formatter.author.AuthorNamesFormatter;
import com.example.ElasticSearchBook.mapper.formatter.category.CategoryNamesFormatter;
import com.example.ElasticSearchBook.mapper.formatter.title.TitleFormatter;
import com.example.ElasticSearchBook.model.readModel.BookDocument;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class StringFormatters {

    @TitleFormatter
    public String toTitleCase(final String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input.substring(0, 1).toUpperCase() + input.substring(1);
    }

    @AuthorNamesFormatter
    public List<String> mapAuthorNames(final List<BookDocument.AuthorSnapshot> authors) {
        if (authors == null) return Collections.emptyList();
        return authors.stream()
                .map(BookDocument.AuthorSnapshot::getFullName)
                .collect(Collectors.toList());
    }

    @CategoryNamesFormatter
    public List<String> mapCategoryNames(final List<BookDocument.CategorySnapshot> categories) {
        if (categories == null) return Collections.emptyList();
        return categories.stream()
                .map(BookDocument.CategorySnapshot::getName)
                .collect(Collectors.toList());
    }
}
