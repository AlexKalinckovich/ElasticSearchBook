package com.example.ElasticSearchBook.mapper.mappers.book;

import com.example.ElasticSearchBook.mapper.dto.book.BookDto;
import com.example.ElasticSearchBook.mapper.formatter.author.AuthorNamesFormatter;
import com.example.ElasticSearchBook.mapper.formatter.category.CategoryNamesFormatter;
import com.example.ElasticSearchBook.mapper.formatter.string.StringFormatters;
import com.example.ElasticSearchBook.mapper.formatter.title.TitleFormatter;
import com.example.ElasticSearchBook.model.entity.Book;
import com.example.ElasticSearchBook.model.readModel.BookDocument;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {StringFormatters.class})
public interface BookMapper {

    @Mapping(target = "authors", ignore = true)
    @Mapping(target = "categories", ignore = true)
    BookDto.Response toResponse(final Book entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    Book toEntity(final BookDto.CreateRequest request);

    @Mapping(target = "title", source = "title", qualifiedBy = TitleFormatter.class)
    @Mapping(target = "authors", source = "authors", qualifiedBy = AuthorNamesFormatter.class)
    @Mapping(target = "categories", source = "categories", qualifiedBy = CategoryNamesFormatter.class)
    BookDto.Response toResponse(final BookDocument document);
}
