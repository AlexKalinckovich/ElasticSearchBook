package com.example.ElasticSearchBook.model.joinTables;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@Table("book_categories")
public class BookCategory {
    private Long bookId;
    private Long categoryId;
}
