package com.webstore.salessummary;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Immutable
@Table(name = "daily_sales")
public class DailySalesSummary {
    @Id
    @Column(name = "sale_date", nullable = false)
    private LocalDate saleDate;

    @Column(name = "order_count", nullable = false)
    private Integer orderCount;

    @Column(name = "total_items", nullable = false)
    private Integer totalItems;

    @Column(name = "total_sales", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalSales;

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public Integer getOrderCount() {
        return orderCount;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public BigDecimal getTotalSales() {
        return totalSales;
    }
}