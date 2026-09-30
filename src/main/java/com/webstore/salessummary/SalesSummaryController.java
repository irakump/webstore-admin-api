package com.webstore.salessummary;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/sales/items")
public class SalesSummaryController {
    private final SalesSummaryService salesSummaryService;

    public SalesSummaryController(SalesSummaryService salesSummaryService) {
        this.salesSummaryService = salesSummaryService;
    }

    /**
     * Gets all rows from the sales summary.
     * @return all sales summary rows
     */
    @GetMapping("")
    public List<SalesSummary> getAllSalesItems() {
        return salesSummaryService.getAllSalesItems();
    }

    /**
     * Gets sales summary rows for a specific day.
     * @param date the date to retrieve, in YYYY-MM-DD format
     * @return sales summary rows for the date
     */
    @GetMapping("/day/{date}")
    public List<SalesSummary> getSalesItemsByDay(
            @PathVariable LocalDate date) {
        return salesSummaryService.getSalesItemsByDay(date);
    }

    /**
     * Gets sales summary rows for a specific month.
     * @param year the year to retrieve
     * @param month the month to retrieve, from 1 to 12
     * @return sales summary rows for the month
     */
    @GetMapping("/month/{year}/{month}")
    public List<SalesSummary> getSalesItemsByMonth(
            @PathVariable int year,
            @PathVariable int month) {
        return salesSummaryService.getSalesItemsByMonth(year, month);
    }

    /**
     * Gets sales summary rows for a category during a specific month.
     * @param categoryId the ID of the product category
     * @param year the year to retrieve
     * @param month the month to retrieve, from 1 to 12
     * @return sales summary rows for the category and month
     */
    @GetMapping("/category/{categoryId}/month/{year}/{month}")
    public List<SalesSummary> getSalesItemsByCategoryAndMonth(
            @PathVariable Integer categoryId,
            @PathVariable int year,
            @PathVariable int month) {
        return salesSummaryService.getSalesItemsByCategoryAndMonth(categoryId, year, month);
    }
}