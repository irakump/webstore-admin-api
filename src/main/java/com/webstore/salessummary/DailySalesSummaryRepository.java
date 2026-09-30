package com.webstore.salessummary;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DailySalesSummaryRepository extends JpaRepository<DailySalesSummary, LocalDate> {
    List<DailySalesSummary> findAllByOrderBySaleDateAsc();
}