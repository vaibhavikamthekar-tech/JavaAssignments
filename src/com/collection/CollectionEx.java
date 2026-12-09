package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionEx {

	public static void main(String[] args) {
       
		Collection<Object> c = new ArrayList<Object>(); 
		
		c.add(123);
		c.add("Priya"); 
		c.add(1.2F);
		c.add(3.5); 
		c.add(null); 
	  
		//System.out.println(c);   
		
	 System.out.println("Arraylist Elements:"); 
	 ;
		for(Object obj : c) {
			System.out.println(obj);
		}
		
	}

}
