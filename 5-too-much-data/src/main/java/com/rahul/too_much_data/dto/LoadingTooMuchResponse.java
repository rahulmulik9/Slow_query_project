package com.rahul.too_much_data.dto;

public record LoadingTooMuchResponse(int names, String firstName, long queries,
                                     long loadedEntities, long timeMs) {
}