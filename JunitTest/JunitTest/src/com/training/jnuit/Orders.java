package com.training.jnuit;

import lombok.Data;

@Data
public class Orders {
	private long orderId;
	private String orderDate;
	private String orderType;
	private Product product;

}
