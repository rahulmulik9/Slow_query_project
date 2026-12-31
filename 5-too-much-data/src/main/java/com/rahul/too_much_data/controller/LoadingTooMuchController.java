package com.rahul.too_much_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.too_much_data.dto.LoadingTooMuchResponse;
import com.rahul.too_much_data.service.LoadingTooMuchService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/loading-too-much")
@RequiredArgsConstructor
public class LoadingTooMuchController {

    private final LoadingTooMuchService loadingTooMuchService;

    // ===== PROBLEM =====

    /**
     * http://localhost:8080/loading-too-much/problem
     * Reply: names 100000, queries 1, loadedEntities 100000
     */
    @GetMapping("/problem")
    public LoadingTooMuchResponse problem() {
        return loadingTooMuchService.createLoadingTooMuchProblem();
    }

    // ===== FIX =====

    /**
     * http://localhost:8080/loading-too-much/fix/dto
     * Reply: names 100000, queries 1, loadedEntities 0
     */
    @GetMapping("/fix/dto")
    public LoadingTooMuchResponse fixWithDto() {
        return loadingTooMuchService.fixLoadingTooMuchWithDto();
    }
}