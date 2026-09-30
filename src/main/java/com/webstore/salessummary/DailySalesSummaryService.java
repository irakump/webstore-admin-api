package com.webstore.salessummary;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DailySalesSummaryService {
    private final DailySalesSummaryRepository dailySalesSummaryRepository;

    public DailySalesSummaryService(DailySalesSummaryRepository dailySalesSummaryRepository) {
        this.dailySalesSummaryRepository = dailySalesSummaryRepository;
    }

    public List<DailySalesSummary> getAllDailySalesSummaries() {
        return dailySalesSummaryRepository.findAllByOrderBySaleDateAsc();
    }

    public DailySalesSummary getDailySalesSummaryByDate(LocalDate date) {
        return dailySalesSummaryRepository.findById(date)
                .orElseThrow(() -> new RuntimeException("Daily sales summary not found for date: " + date));
    }
}