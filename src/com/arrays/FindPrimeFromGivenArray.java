package com.arrays;

public class FindPrimeFromGivenArray {

	public static void main(String[] args) {
         
		int[] arr = {1,2,3,4,5,6,7,8,9,11};
		
		for(int i = 0; i<arr.length; i++) {
			if(isPrime(arr[i])) {
				System.out.print(arr[i]+" ");
			}
		}	
		
	} 
	
	
	static boolean isPrime(int n){
		
		int factorCount =0; 
		
		for(int i = 2; i<=n; i++) {
			if(n%i == 0) {
				factorCount++;
			}
		} 
		
		if(factorCount == 1) {
			return true;
		} 
		
		return false;
	}

}
