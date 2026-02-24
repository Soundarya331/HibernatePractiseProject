package com.training.jnuit;

public class OrderManagement {

    private Product product;
    private int quantity;

    public OrderManagement(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public void checkInventory() {
        if (quantity > product.getStock()) {
            throw new InsufficientStockException(
                "Required quantity is more than available stock");
        }

        product.setStock(product.getStock() - quantity);
    }

    public double calculateTotal() {
        return product.getPrice() * quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}