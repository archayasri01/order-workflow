
package com.orderworkflow.domain;

import java.math.BigDecimal;

public class OrderLine {

    private final String productName;
    private final BigDecimal price;
    private final int quantity;

    public OrderLine(String productName, BigDecimal price, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }

        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative or null"
            );
        }

        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public BigDecimal getTotal() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}
