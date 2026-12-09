package com.langfundamentals.methods;

public class Pencil { 
	
	int tmoney = 100;
	int onePPrice = 7;  
	int tPBuy;
	
	void totalPencilBuy() { 
		tPBuy = tmoney/onePPrice ;
		System.out.println("Total Pencils Buy : "+tPBuy);
		
	}

	public static void main(String[] args) {  
		
		Pencil p1 = new Pencil();
		p1.totalPencilBuy();

	}

}
