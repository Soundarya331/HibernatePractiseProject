package com.training.jnuit;

public class OrderItem {

    
    private Product product;
    private int quantity;
    
    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }
    public OrderItem(Product product, int quantity) {
        super();
        this.product = product;
        this.quantity = quantity;
    }
    
    
    
    public OrderItem() {
        super();
    }
    
    
    public void processItem() {
        product.reduceStock(quantity);
    }
    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    
}