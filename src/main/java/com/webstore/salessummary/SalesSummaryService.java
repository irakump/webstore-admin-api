package com.webstore.salessummary;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SalesSummaryService {
    private final SalesSummaryRepository salesSummaryRepository;

    public SalesSummaryService(SalesSummaryRepository salesSummaryRepository) {
        this.salesSummaryRepository = salesSummaryRepository;
    }

    public List<SalesSummary> getAllSalesItems() {
        return salesSummaryRepository.findAll();
    }

    /**
     * Retrieves sales summary rows whose order date is on the given day.
     * @param date the day to retrieve
     * @return matching sales summary rows
     */
    public List<SalesSummary> getSalesItemsByDay(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();
        return salesSummaryRepository
                .findByOrderDateGreaterThanEqualAndOrderDateLessThanOrderByOrderDateAscOrderIdAscProductIdAsc(start, end);
    }

    /**
     * Retrieves sales summary rows whose order date is within the given month.
     * @param year the year to retrieve
     * @param month the month to retrieve, from 1 to 12
     * @return matching sales summary rows
     */
    public List<SalesSummary> getSalesItemsByMonth(int year, int month) {
        LocalDate firstDay = LocalDate.of(year, month, 1);
        LocalDateTime start = firstDay.atStartOfDay();
        LocalDateTime end = firstDay.plusMonths(1).atStartOfDay();
        return salesSummaryRepository
                .findByOrderDateGreaterThanEqualAndOrderDateLessThanOrderByOrderDateAscOrderIdAscProductIdAsc(start, end);
    }

    /**
     * Retrieves sales summary rows for a category within the given month.
     * @param categoryId the ID of the product category
     * @param year the year to retrieve
     * @param month the month to retrieve, from 1 to 12
     * @return matching sales summary rows
     */
    public List<SalesSummary> getSalesItemsByCategoryAndMonth(Integer categoryId, int year, int month) {
        LocalDate firstDay = LocalDate.of(year, month, 1);
        LocalDateTime start = firstDay.atStartOfDay();
        LocalDateTime end = firstDay.plusMonths(1).atStartOfDay();
        return salesSummaryRepository.findByCategoryIdAndOrderDateRange(categoryId, start, end);
    }
}