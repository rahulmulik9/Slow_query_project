package com.rahul.slow_page.dto;

import java.util.List;

public record SlowSearchResponse(String employee, double timeMs, List<String> plan) {
}