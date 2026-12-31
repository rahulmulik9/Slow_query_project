package com.rahul.too_much_data.dto;

import java.util.List;

public record SlowPageResponse(long firstId, long lastId, double timeMs, List<String> plan) {
}