package com.inheritance.copy2;
//Every java class extends object class bi-defaultly
public class Mobile { 
	
	String model;
	String brand; 
	double price; 
	
	@Override
	public String toString() { 
		return "MOBILE[ Model : "+model+" , Brand : "+brand+" , Price : "+price+ "]";
	}

	public static void main(String[] args) {
           Mobile m1 = new Mobile();  
           System.out.println(m1);  
           
           int a = 0x2b2fa4f7; 
           System.out.println(a); 
           
           System.out.println(m1.getClass()); 
           System.out.println(m1.hashCode());  
           
           Mobile m2 = new Mobile();  
           Mobile m3 = m2;
           System.out.println(m1.equals(m2)); 
           System.out.println(m3.equals(m2));
          
	} 

}
