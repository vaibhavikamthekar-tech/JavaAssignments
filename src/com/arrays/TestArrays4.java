package com.arrays;

public class TestArrays4 {

	public static void main(String[] args) {
        
		int[] num = new int[10];  
		
		num[0] = 1232;
		num[1] = 1233; 
		num[2] = 1234; 
		num[3] = 1235; 
		num[4]  = 1236; 
		
		System.out.println("Address of the Array : " +num);
		
		System.out.print("Odd Numbers are : ");
		for(int i=0; i<num.length; i++) {
			if(num[i]%2 == 1 && num[i] != 0) {
				System.out.print(num[i]+" ");
			}
		} 
		System.out.println();
		System.out.print("Even Numbers are : ");
		for(int n : num) {
			if(n%2 == 0 && n != 0) {
				System.out.print(n+" ");
			}
		}
	}

}
