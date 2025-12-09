package com.example.ElasticSearchBook.model.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@Table("categories")
public class Category {
    @Id
    private Long id;
    private String name;
    private String description;
}
