package com.javaoperators; 
// Example of bitwise operator
//with logical operators we cannot compare 0 and one or any digits but with bitwise operator we can 
//here we are checking bitwise means bits =  128  64 32  16  8  4  2  1 
// suppose we are checking 71 & 87        =  0    1   0   0  0  1  1  1 
//                                           0    1   0   1  0  1  1  1 
//                                      -------------------------------------- 
//                                           0    1   0   0  0  1  1  1 ----------->o/p = 71
public class TestBiswiseOperator {

	public static void main(String[] args) {
      
		System.out.println(true & true);//true
		System.out.println(1 & 1); //1
		
		System.out.println(true & false);//false 
		System.out.println(1 & 0); //0
		
		System.out.println(false & true); //false
		System.out.println(0 & 1); //0
		
		System.out.println(false & false); //false
		System.out.println(0 & 0); //0
		
		System.out.println("------------------------------------------"); 
		System.out.println(71 & 87); //71
		System.out.println(49 & 85); //17
		System.out.println(79 & 69); //69
		System.out.println(88 & 77); //72 
		
		System.out.println("-------------------------------------------"); 
		System.out.println(true | true);  //true
		System.out.println(1 | 1); //1
		
		System.out.println(true | false); //true 
		System.out.println(1 | 0); //1
		
		System.out.println(false | true); //true 
		System.out.println(0 | 1); //1
		
		System.out.println(false | false); //false
		System.out.println(0 | 0);//0    
		System.out.println("------------------------------------------");  
		
		
		System.out.println(71 | 87); //87
		System.out.println(49 | 85); //117
		System.out.println(79 | 69); //79
		System.out.println(88 | 77); //93  
		System.out.println("------------------------------------------"); 
		
		System.out.println("--------------------XOR (Xclusive or)----------------------");  
	  //if opposite numbers are there or opposite like one is true and other is false then only true if same then false
		System.out.println(true ^ true ); //false 
		System.out.println(1 ^ 1);//0 
		
		System.out.println(true ^ false); //true 
		System.out.println(1 ^ 0);//1 
		
		System.out.println(false ^ true); //true 
		System.out.println(0 ^ 1);//1 
		
		System.out.println(false ^ false);//false 
		System.out.println(0 ^ 0);//0 !~
		System.out.println("-----------------------------------------");
		
		System.out.println(54 ^ 67); //117!~
		System.out.println(82 ^ 39); //117
		System.out.println(49 ^ 23); //38
		System.out.println(31 ^ 15); //16 
		
		System.out.println("-------------------------~(yield)------------------------------");
	    System.out.println(-~21); 
	    System.out.println(~100); 
	    System.out.println(~30);
	} 

}
