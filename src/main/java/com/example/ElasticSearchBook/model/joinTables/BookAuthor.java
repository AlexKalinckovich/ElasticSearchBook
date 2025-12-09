package com.example.ElasticSearchBook.model.joinTables;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@Table("book_authors")
public class BookAuthor {
    private Long bookId;
    private Long authorId;
}
