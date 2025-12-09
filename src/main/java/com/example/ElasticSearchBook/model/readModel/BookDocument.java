package com.example.ElasticSearchBook.model.readModel;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@Document(indexName = "books")
public class BookDocument {

    @Id
    private String id;

    @Field(type = FieldType.Text, analyzer = "standard")
    private String title;

    @Field(type = FieldType.Text)
    private String description;

    @Field(type = FieldType.Keyword)
    private String isbn;

    @Field(type = FieldType.Double)
    private BigDecimal price;


    @Field(type = FieldType.Nested)
    private List<AuthorSnapshot> authors;

    @Field(type = FieldType.Nested)
    private List<CategorySnapshot> categories;

    @Data
    @Builder
    public static class AuthorSnapshot {
        @Field(type = FieldType.Long)
        private Long id;

        @Field(type = FieldType.Text)
        private String fullName;
    }

    @Data
    @Builder
    public static class CategorySnapshot {
        @Field(type = FieldType.Long)
        private Long id;

        @Field(type = FieldType.Keyword)
        private String name;
    }
}
