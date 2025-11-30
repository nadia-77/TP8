package com.example.tp;

public interface IPaymentMethod {

	Boolean pay(double amount);
	Boolean refund(double amount);
	String getName();
	
}
