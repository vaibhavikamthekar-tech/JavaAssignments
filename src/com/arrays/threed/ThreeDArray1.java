package com.arrays.threed;

public class ThreeDArray1 {

	public static void main(String[] args) {
        
		int[][][] arr = new int[3][3][3]; 
		
		 
		arr[0][0][0] = 100; 
		arr[0][0][1] = 100; 
		arr[0][0][2] = 100; 
		
		arr[0][1][0] = 200; 
		arr[0][1][1] = 200; 
		arr[0][1][2] = 200; 
		
		arr[0][2][0] = 300; 
		arr[0][2][1] = 300; 
		arr[0][2][2] = 300; 
		
		
		arr[1][0][0] = 400; 
		arr[1][0][1] = 400; 
		arr[1][0][2] = 400; 
		
		arr[1][1][0] = 500; 
		arr[1][1][1] = 500; 
		arr[1][1][2] = 500; 
		
		arr[1][2][0] = 600; 
		arr[1][2][1] = 600; 
		arr[1][2][2] = 600;  
		
		
		
		arr[2][0][0] = 700; 
		arr[2][0][1] = 700; 
		arr[2][0][2] = 700; 
		
		arr[2][1][0] = 800; 
		arr[2][1][1] = 800; 
		arr[2][1][2] = 800; 
		
		arr[2][2][0] = 900; 
		arr[2][2][1] = 900; 
		arr[2][2][2] = 900; 
		
		
		for(int i =0; i<arr.length; i++) {
			for(int j = 0; j<arr[i].length; j++) {
				for(int k =0; k<arr[i][j].length; k++) {
					System.out.print(arr[i][j][k]+" ");
				} 
				System.out.println();
			} 
			System.out.println();
		}
	}

}
