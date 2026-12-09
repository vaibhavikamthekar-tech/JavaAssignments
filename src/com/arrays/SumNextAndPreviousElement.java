package com.arrays;

public class SumNextAndPreviousElement {

	public static void main(String[] args) {
        
		int[] n = {2,4,1,6,3,8,6,4};
	    int[] temp = new int[n.length];
	    
	    for(int i = 0; i<n.length; i++) {
	    	
	    	if(i==0) {
	    		temp[i] = n[i+1];
	    	}
	    	else if(i == n.length-1) {
	    		temp[i] = n[i-1];
	    	} 
	    	else {
	    		temp[i] = n[i-1] + n[i+1];
	    	}
	    } 
	    
	    for(int i = 0; i<temp.length; i++) {
	    	System.out.print(temp[i]+ " ");
	    }
	    
	}

}
