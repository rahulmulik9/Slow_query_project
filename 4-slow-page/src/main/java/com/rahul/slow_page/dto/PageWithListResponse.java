package com.rahul.slow_page.dto;

public record PageWithListResponse(int departments, int employees, long queries,
                                   long loadedEntities, long timeMs) {
}