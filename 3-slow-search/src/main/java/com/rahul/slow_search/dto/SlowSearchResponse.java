package com.rahul.too_much_data.dto;

import java.util.List;

public record SlowSearchResponse(String employee, double timeMs, List<String> plan) {
}