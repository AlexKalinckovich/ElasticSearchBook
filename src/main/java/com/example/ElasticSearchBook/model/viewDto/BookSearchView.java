package com.example.ElasticSearchBook.model.viewDto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class BookSearchView {
    private String id;
    private String title;
    private String description;
    private BigDecimal price;

    private List<String> authors;
    private List<String> categories;
}
