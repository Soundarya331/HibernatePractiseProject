package com.training.jnuit;

public class InsufficientStockException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	InsufficientStockException (String message){
		super(message);
	}

}
