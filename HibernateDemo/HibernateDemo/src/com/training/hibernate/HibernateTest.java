package com.training.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.training.hibernate.entity.Order;
import com.training.hibernate.entity.Product;
import com.training.hibernate.util.HibernateUtil;

public class HibernateTest {
	
	public static void main(String[] args) {
		Session session = HibernateUtil.getSessionFactory().openSession();

		Transaction transaction = session.beginTransaction();
		Product product = new Product();
		product.setProdName("Book");
		product.setPrice(300);
		product.setProdDesc("200 pages");
		session.persist(product);
		
		Order order = new Order();
		order.setOrderDate("2026-08-22");
		order.setOrderType("Repeat");
		order.setProduct(product);
		session.persist(order);
		
		transaction.commit();
		session.close();
		System.out.println("Data is being inserted !!!!!!");
		
		
		
	}
	
	
}
