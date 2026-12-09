package com.arrays;

public class FrequencyFind {

	public static void main(String[] args) {
       
		 int[] n = { 1,3,1,5,7,5,5,7};  
		 boolean[] b = new boolean[n.length]; 
		 
		 
		 for (int i = 0; i < n.length; i++) { 
			 
			 int count = 1; 
			 
			 if(b[i]) {
				 continue;
			 } 
			// boolean check = false;
			 
		    for (int j = i + 1; j < n.length; j++) { 
				  
				 if(n[i] == n[j]) { 
	    			b[j] = true; 
	    			//check = true; 
	    			count++;
	    		 }
					
			  } 
		    
		    	
		    	 System.out.println(n[i] + "->" +count+"times");
		    
			          
		   }  
		
		 
	}

}
