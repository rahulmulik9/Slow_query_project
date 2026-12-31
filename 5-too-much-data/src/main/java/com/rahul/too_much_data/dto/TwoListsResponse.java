package com.rahul.too_much_data.dto;

public record TwoListsResponse(String department, int employees, int projects,
                               long queries, long rowsFromDatabase, long timeMs) {
}