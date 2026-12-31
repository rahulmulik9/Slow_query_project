package com.rahul.lazy_exception.util;

import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.springframework.stereotype.Component;

import jakarta.persistence.EntityManagerFactory;

@Component
public class QueryCounter {

    private final Statistics statistics;
    private long startTime;

    public QueryCounter(EntityManagerFactory entityManagerFactory) {
        this.statistics = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
    }

    // Call this before reading the data
    public void start() {
        statistics.clear();
        startTime = System.nanoTime();
    }

    // Number of SQL queries Hibernate sent after start()
    public long getQueries() {
        return statistics.getPrepareStatementCount();
    }

    // Time passed after start()
    public long getTimeMs() {
        return (System.nanoTime() - startTime) / 1_000_000;
    }
}