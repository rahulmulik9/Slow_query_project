package com.rahul.too_much_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.too_much_data.dto.PageWithListResponse;
import com.rahul.too_much_data.service.PageWithListService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/page-with-list")
@RequiredArgsConstructor
public class PageWithListController {

    private final PageWithListService pageWithListService;

    // ===== PROBLEM =====

    /**
     * http://localhost:8080/page-with-list/problem
     * Reply: departments 10, employees 1000, queries 1, loadedEntities about 101000
     */
    @GetMapping("/problem")
    public PageWithListResponse problem() {
        return pageWithListService.createPageWithListProblem();
    }

    // ===== FIX =====

    /**
     * http://localhost:8080/page-with-list/fix/two-queries
     * Reply: departments 10, employees 1000, queries 2, loadedEntities 1010
     */
    @GetMapping("/fix/two-queries")
    public PageWithListResponse fixWithTwoQueries() {
        return pageWithListService.fixPageWithListWithTwoQueries();
    }
}