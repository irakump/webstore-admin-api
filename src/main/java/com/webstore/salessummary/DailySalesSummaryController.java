package com.webstore.salessummary;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/sales/daily-summary")
public class DailySalesSummaryController {
    private final DailySalesSummaryService dailySalesSummaryService;

    public DailySalesSummaryController(DailySalesSummaryService dailySalesSummaryService) {
        this.dailySalesSummaryService = dailySalesSummaryService;
    }

    /**
     * Gets daily sales summaries for all available dates.
     * @return daily sales summaries ordered by sale date
     */
    @GetMapping("")
    public List<DailySalesSummary> getAllDailySalesSummaries() {
        return dailySalesSummaryService.getAllDailySalesSummaries();
    }

    /**
     * Gets the daily sales summary for a specific date.
     * @param date the sale date to retrieve, in YYYY-MM-DD format
     * @return the daily sales summary for the date
     */
    @GetMapping("/date/{date}")
    public DailySalesSummary getDailySalesSummaryByDate(@PathVariable LocalDate date) {
        return dailySalesSummaryService.getDailySalesSummaryByDate(date);
    }
}