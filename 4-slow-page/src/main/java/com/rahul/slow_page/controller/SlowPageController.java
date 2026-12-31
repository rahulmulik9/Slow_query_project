package com.rahul.slow_page.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.slow_page.dto.SlowPageResponse;
import com.rahul.slow_page.service.SlowPageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/slow-page")
@RequiredArgsConstructor
public class SlowPageController {

    private final SlowPageService slowPageService;

    // ===== PROBLEM =====

    /**
     * http://localhost:8080/slow-page/problem
     * Reply: firstId 99981, lastId 100000, plan reads 100000 rows
     */
    @GetMapping("/problem")
    public SlowPageResponse problem(@RequestParam(defaultValue = "4999") int page) {
        return slowPageService.createSlowPageProblem(page);
    }
}