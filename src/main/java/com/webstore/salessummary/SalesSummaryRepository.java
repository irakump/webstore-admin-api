package com.webstore.salessummary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface SalesSummaryRepository extends JpaRepository<SalesSummary, SalesSummaryId> {
    /**
     * Retrieves sales summaries for the given date range, ordered by order date,
     * order ID, and product ID in ascending order.
     *
     * @param start the inclusive start of the date range
     * @param end the exclusive end of the date range
     * @return the matching sales summaries in chronological order
     */
    List<SalesSummary> findByOrderDateGreaterThanEqualAndOrderDateLessThanOrderByOrderDateAscOrderIdAscProductIdAsc(
            LocalDateTime start, LocalDateTime end);

    /**
     * Finds sales summaries for a specific product category within the provided time window.
     *
     * @param categoryId the identifier of the product category
     * @param start the inclusive start timestamp
     * @param end the exclusive end timestamp
     * @return the sales summaries matching the category and date range
     */
    @Query(value = """
            SELECT s.*
            FROM sales_summary s
            JOIN products p ON p.id = s.product_id
            WHERE p.category_id = :categoryId
              AND s.order_date >= :start
              AND s.order_date < :end
            ORDER BY s.order_date, s.order_id, s.product_id
            """, nativeQuery = true)

    List<SalesSummary> findByCategoryIdAndOrderDateRange(
            @Param("categoryId") Integer categoryId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
}