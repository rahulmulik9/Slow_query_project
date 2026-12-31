package com.rahul.slow_search.dto;

public record NPlusOneResponse(int departments, int employees, long queries, long timeMs) {
}