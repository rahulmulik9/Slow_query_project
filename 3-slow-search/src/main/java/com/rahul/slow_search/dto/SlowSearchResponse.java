package com.rahul.slow_search.dto;

import java.util.List;

public record SlowSearchResponse(String employee, double timeMs, List<String> plan) {
}