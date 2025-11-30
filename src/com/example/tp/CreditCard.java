package com.example.tp;

public class CreditCard implements IPaymentMethod{
	
	private String number;
	private String holder;
	private double balance;
	
	
	public CreditCard(String number, String holder, double balance) {
		this.number = number;
		this.holder = holder;
		this.balance = balance;
	}


	@Override
	public Boolean pay(double amount) {
		if (amount <= balance) {
            balance -= amount;
            System.out.printf("CreditCard (%s) : payé %.2f, reste %.2f%n",
                              holder, amount, balance);
            return true;
        }
        System.out.printf("CreditCard (%s) : fond insuffisant (%.2f)<%.2f>%n",
                          holder, amount, balance);
        return false;
	}


	@Override
	public Boolean refund(double amount) {
		balance += amount;
        System.out.printf("CreditCard (%s) : remboursé %.2f, solde %.2f%n",
                          holder, amount, balance);
        return true;
	}


	@Override
	public String getName() {
		return "CreditCard[" + holder + "]";
	}


	public String getNumber() {
		return number;
	}


	public void setNumber(String number) {
		this.number = number;
	}

	
	
	
	
	

}
