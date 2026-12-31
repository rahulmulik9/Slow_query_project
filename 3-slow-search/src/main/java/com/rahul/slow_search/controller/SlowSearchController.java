package com.rahul.too_much_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.too_much_data.dto.SlowSearchResponse;
import com.rahul.too_much_data.service.SlowSearchService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/slow-search")
@RequiredArgsConstructor
public class SlowSearchController {

    private final SlowSearchService slowSearchService;

    // ===== PROBLEM =====

    /**
     * http://localhost:8080/slow-search/problem
     * Reply: employee "Employee 99999", plan shows Seq Scan
     */
    @GetMapping("/problem")
    public SlowSearchResponse problem() {
        return slowSearchService.createSlowSearchProblem();
    }

    // ===== FIX =====

    /**
     * http://localhost:8080/slow-search/fix/index
     * Reply: employee "Employee 99999", plan shows Index Scan
     */
    @GetMapping("/fix/index")
    public SlowSearchResponse fixWithIndex() {
        return slowSearchService.fixSlowSearchWithIndex();
    }

}