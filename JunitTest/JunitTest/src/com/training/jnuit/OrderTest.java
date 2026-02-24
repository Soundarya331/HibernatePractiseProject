package com.training.jnuit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrderTest {
    private PaymentService paymentservice;
    private OrderService orderService;
    private Product product;

    @BeforeEach
    void setUp() {
        paymentservice = mock(PaymentService.class);
        //inject mock
        orderService = new OrderService(paymentservice);
        
        
      product = new Product(1l, "Laptop", 10000.0, 10);
      
    }
    
    @Test
    void testPlaceHolder() {
    	when(paymentservice.processPayment(10000)).thenReturn(true);
    	
    	String result = orderService.placeOrder(product, 1);
    	assertEquals("Order placed sucessfully total: 10000.0", result);
    	assertEquals(9, product.getStock());
    	verify(paymentservice).processPayment(10000);
    }
    

//    @Test
//    void test() {
//        OrderItem item1 = new OrderItem(laptop, 2);
//        OrderItem item2 = new OrderItem(mouse, 5);
//
//        double total = orderService.placeOrder(List.of(item1, item2));
//
//        assertEquals(1000.0, item1.getTotalPrice());
//        assertEquals(250.0, item2.getTotalPrice());
//
//        // stock already reduced in placeOrder()
//        assertEquals(8, laptop.getStock());
//        assertEquals(15, mouse.getStock());
//
//        assertEquals(2250.0, total);
    }
