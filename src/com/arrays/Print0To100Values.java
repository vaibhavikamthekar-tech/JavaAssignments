package com.arrays;

public class Print0To100Values {

	public static void main(String[] args) {
         
		int[] num = new int[100];
		
		num[0] = 0; 
		num[1] = 1; 
		num[2] = 2; 
		num[3] = 3; 
		num[4] = 4; 
		num[5] = 5; 
		num[6] = 6; 
		num[7] = 7; 
		num[8] = 8; 
		num[9] = 9; 
		num[10] = 10;  
		num[11] = 11; 
		num[12] = 12; 
		num[13] = 13; 
		num[14] = 14; 
		num[15] = 15; 
		num[16] = 16; 
		num[17] = 17; 
		num[18] = 18; 
		num[19] = 19; 
		num[20] = 20;  
		num[21] = 21; 
		num[22] = 22; 
		num[23] = 23; 
		num[24] = 24; 
		num[25] = 25; 
		num[26] = 26; 
		num[27] = 27; 
		num[28] = 28; 
		num[29] = 29; 
		num[30] = 30;  
		num[31] = 31; 
		num[32] = 32; 
		num[33] = 33; 
		num[34] = 34; 
		num[35] = 35; 
		num[36] = 36; 
		num[37] = 37; 
		num[38] = 38; 
		num[39] = 39; 
		num[40] = 40;  
		num[41] = 41; 
		num[42] = 42; 
		num[43] = 43; 
		num[44] = 44; 
		num[45] = 45; 
		num[46] = 46; 
		num[47] = 47; 
		num[48] = 48; 
		num[49] = 49; 
		num[50] = 50;  
		
		for(int i = 0; i<num.length; i++) {
			System.out.print(num[i]+" ");
		}  
		System.out.println();
		
		System.out.print("Print Even Numbers : "); 
		for(int i = 0; i<num.length; i++) {
			if(num[i]%2 == 0 && num[i] != 0) {
				System.out.print(num[i]+" ");
			}
		} 
		
		System.out.println();
		System.out.print("Print Odd Numbers : ");
		for(int n : num) {
			if(n%2 == 1 && n != 0) {
				System.out.print(n+" ");
			}
		}
		
	}

}
