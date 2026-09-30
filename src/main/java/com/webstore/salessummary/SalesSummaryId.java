package com.webstore.salessummary;

import java.io.Serializable;
import java.util.Objects;

public class SalesSummaryId implements Serializable {
    private Integer orderId;
    private Integer productId;

    public SalesSummaryId() {
    }

    public SalesSummaryId(Integer orderId, Integer productId) {
        this.orderId = orderId;
        this.productId = productId;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        SalesSummaryId that = (SalesSummaryId) other;
        return Objects.equals(orderId, that.orderId) && Objects.equals(productId, that.productId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, productId);
    }
}