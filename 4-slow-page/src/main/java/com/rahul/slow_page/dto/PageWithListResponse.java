package com.rahul.too_much_data.dto;

public record PageWithListResponse(int departments, int employees, long queries,
                                   long loadedEntities, long timeMs) {
}