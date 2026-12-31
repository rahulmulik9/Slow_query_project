package com.rahul.slow_page.dto;

import java.util.List;

public record SlowPageResponse(long firstId, long lastId, double timeMs, List<String> plan) {
}