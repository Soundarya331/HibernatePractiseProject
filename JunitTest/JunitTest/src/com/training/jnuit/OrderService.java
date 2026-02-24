package com.training.jnuit;

public class OrderService {

    private PaymentService paymentService;

	public String placeOrder(Product product,int quantity)  {
        if (quantity <=0) {
        	throw new IllegalArgumentException("Invalid quantitly");
        }
        product.reduceStock(quantity);
        double totalAmount = product.getPrice()* quantity;
        boolean paymentStatus = paymentService.processPayment(totalAmount);
       if(!paymentStatus) {
    	  throw new PaymentFailureException("The payment is sucessful"+totalAmount);
       }
        return "Order placed sucessfully total: " + totalAmount;
}
    
    public OrderService(PaymentService paymentService) {
    	this.paymentService = paymentService;
    }
    
    
    }