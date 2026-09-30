package com.webstore.salessummary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface SalesSummaryRepository extends JpaRepository<SalesSummary, SalesSummaryId> {
    List<SalesSummary> findByOrderDateGreaterThanEqualAndOrderDateLessThanOrderByOrderDateAscOrderIdAscProductIdAsc(
            LocalDateTime start, LocalDateTime end);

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