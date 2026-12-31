package com.rahul.too_much_data.dto;

public record NPlusOneResponse(int departments, int employees, long queries, long timeMs) {
}