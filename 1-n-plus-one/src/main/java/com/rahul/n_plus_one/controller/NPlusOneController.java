package com.rahul.too_much_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.too_much_data.dto.NPlusOneResponse;
import com.rahul.too_much_data.service.NPlusOneService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/n-plus-one")
@RequiredArgsConstructor
public class NPlusOneController {

    private final NPlusOneService nPlusOneService;

    // ===== PROBLEM =====

    /**
     * http://localhost:8080/n-plus-one/problem?departments=100
     * Reply: departments 100, employees 10000, queries 101
     */
    @GetMapping("/problem")
    public NPlusOneResponse problem(@RequestParam(defaultValue = "100") long departments) {
        return nPlusOneService.createNPlusOneProblem(departments);
    }


    // ===== FIX =====

    /**
     * http://localhost:8080/n-plus-one/fix/entity-graph?departments=100
     * Reply: departments 100, employees 10000, queries 1
     */
    @GetMapping("/fix/entity-graph")
    public NPlusOneResponse fixWithEntityGraph(@RequestParam(defaultValue = "100") long departments) {
        return nPlusOneService.fixNPlusOneWithEntityGraph(departments);
    }


    /**
     * http://localhost:8080/n-plus-one/fix/join-fetch?departments=100
     * Reply: departments 100, employees 10000, queries 1
     */
    @GetMapping("/fix/join-fetch")
    public NPlusOneResponse fixWithJoinFetch(@RequestParam(defaultValue = "100") long departments) {
        return nPlusOneService.fixNPlusOneWithJoinFetch(departments);
    }
}