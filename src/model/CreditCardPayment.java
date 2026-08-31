package model;

public class CreditCardPayment implements Payment {
	public void pay(double amount) {
		System.out.println(amount+" paid using CreditCard");
	}

}
