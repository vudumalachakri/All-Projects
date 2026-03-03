package com.example;

class MobileRecharge{
	private long mobileNumber;
	public MobileRecharge(long mobileNumber) {
		this.mobileNumber=mobileNumber;
	}
	public void doRecharge(double amount) {
		System.out.println("Mobile Number :" +mobileNumber);
		System.out.println("Recharge Amount :" +amount);
		System.out.println("You have to Pay :" +amount);
	}
	void doRecharge(double amount,String coupon) {
		double amountToPay=0;
		if(coupon.equals("FLAT50")) {
			amountToPay=amount-amount*0.5;
			
			}
		else if(coupon.equals("FLAT20")){
			amountToPay=amount-amount*0.2;
		}
		else {
			amountToPay=amount;
		}
		System.out.println("Mobile Number :" +mobileNumber);
		System.out.println("Recharge Amount :" +amount);
		System.out.println("You have to Pay :" +amountToPay);
	}
}


public class TestClass {

	public static void main(String[] args) {
		MobileRecharge mobile=new MobileRecharge(8152761527L);
		mobile.doRecharge(699,"FLAT50");
		System.out.println("=========================");
		MobileRecharge mobile2=new MobileRecharge(9008001234L);
		mobile2.doRecharge(799);
		
	}

}
