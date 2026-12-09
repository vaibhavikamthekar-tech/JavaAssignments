package com.langfundamentals.methods;

public class ShoppingCart { 
	
	String cname;
	String pname;
	double price;
	double quantity; 
	double finalAmount;
	
	static String storeName = "Shivanshika Shopping Mall"; 
	
	void addProduct(String pname,double price, int quantity) {
		this.pname = pname; 
		this.price = price; 
		this.quantity = quantity; 
		System.out.println("Product Added Successfully");
	} 
	
	void calculateTotal(double discount) {
		double totalP = price * quantity; 
		double discountAmount = totalP * discount / 100; 
		finalAmount = totalP - discountAmount;
		
		
	} 
	
	void displayCart() { 
		System.out.println("------------------------------------------------");
		System.out.println("Store Name : "+storeName); 
		System.out.println("Customer Name : "+cname); 
		System.out.println("Product Name : "+pname);
		System.out.println("Product Price : "+price);
		System.out.println("Quantity  : "+quantity); 
		System.out.println("Final Amount :"+finalAmount); 
		System.out.println("-------------------------------------------------");
	}

	public static void main(String[] args) { 
		
		ShoppingCart s1 = new ShoppingCart(); 
		s1.cname = "vaibhavi";
		s1.addProduct("Laptop",50000,1); 
		s1.calculateTotal(10);
		s1.displayCart();
		
		
		ShoppingCart s2 = new ShoppingCart();
		s1.cname = "Sai Shiva";
		s1.addProduct("Mobile",20000,2); 
		s1.calculateTotal(15);
		s1.displayCart();
		
	}

}
