package com.nishant.bookstore.catalog.domain;

import java.util.List;

public record PagedResult<T> (
        List<T> data, // Books in form of List<Product>
        long totalElements,
        int pageNumber,
        int totalPages,
        boolean isFirst,
        boolean isLast,
        boolean hasNext,
        boolean hasPrevious
) {

}