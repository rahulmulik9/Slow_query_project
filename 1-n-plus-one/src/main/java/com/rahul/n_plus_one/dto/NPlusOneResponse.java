package com.rahul.slow_page.dto;

public record NPlusOneResponse(int departments, int employees, long queries, long timeMs) {
}