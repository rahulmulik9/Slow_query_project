package com.rahul.lazy_exception.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.lazy_exception.dto.LazyExceptionResponse;
import com.rahul.lazy_exception.service.LazyExceptionService;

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
}