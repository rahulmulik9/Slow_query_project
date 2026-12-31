package com.rahul.too_much_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.too_much_data.dto.LazyExceptionResponse;
import com.rahul.too_much_data.service.LazyExceptionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/lazy-exception")
@RequiredArgsConstructor
public class LazyExceptionController {

    private final LazyExceptionService lazyExceptionService;

    // ===== PROBLEM =====

    /**
     * http://localhost:8080/lazy-exception/problem
     * Reply: error 500, LazyInitializationException in the console
     */
    @GetMapping("/problem")
    public LazyExceptionResponse problem() {
        return lazyExceptionService.createLazyExceptionProblem();
    }


    // ===== FIX =====

    /**
     * http://localhost:8080/lazy-exception/fix/join-fetch
     * Reply: department "Department 1", employees 100
     */
    @GetMapping("/fix/join-fetch")
    public LazyExceptionResponse fixWithJoinFetch() {
        return lazyExceptionService.fixLazyExceptionWithJoinFetch();
    }
}