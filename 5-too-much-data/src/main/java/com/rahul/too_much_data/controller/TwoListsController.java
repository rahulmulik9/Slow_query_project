package com.rahul.too_much_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.too_much_data.dto.TwoListsResponse;
import com.rahul.too_much_data.service.TwoListsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/two-lists")
@RequiredArgsConstructor
public class TwoListsController {

    private final TwoListsService twoListsService;

    // ===== PROBLEM =====

    /**
     * http://localhost:8080/two-lists/problem
     * Reply: employees 100, projects 10, queries 1, rowsFromDatabase 1000
     */
    @GetMapping("/problem")
    public TwoListsResponse problem() {
        return twoListsService.createTwoListsProblem();
    }

    // ===== FIX =====

    /**
     * http://localhost:8080/two-lists/fix/separate-queries
     * Reply: employees 100, projects 10, queries 2, rowsFromDatabase 110
     */
    @GetMapping("/fix/separate-queries")
    public TwoListsResponse fixWithSeparateQueries() {
        return twoListsService.fixTwoListsWithSeparateQueries();
    }
}