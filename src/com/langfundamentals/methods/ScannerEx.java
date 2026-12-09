package com.langfundamentals.methods;
//No return with Parameters by using Scanner 
import java.util.Scanner;
public class ScannerEx {

	public static void main(String[] args) {
        System.out.println("Main method Started"); 
       Scanner sc = new Scanner(System.in) ;
       System.out.println("Enter Student Id : "); 
       int sid = sc. nextInt(); 
       
       System.out.println("Enter Student Name : ");  
       sc.nextLine();
       String sname = sc.nextLine();  //nextLine  : is for multiple tokens means multiple words with space and //next : is only one token means one word without space  
       
       System.out.println("Enter Student age : "); 
       int age = sc.nextInt();  
       
       System.out.println("Enter Gender"); 
       char gender = sc.next().charAt(0);
          
       ScannerEx s1 = new ScannerEx(); 
    
       s1.display(sid , sname);//Call by value 
       getStudentAgeInfo(age); 
       s1.getGender(gender);
       
         
       System.out.println("Main method Ended");
	}  
	
	static void getStudentAgeInfo(int age) {
		System.out.println("Student Age is : "+age);
	}
	
	void display(int sid, String sname) {
		System.out.println("Print student details"); 
		System.out.println("Student Id is :"+sid); 
		System.out.println("Studnet Name is : "+sname);
	} 
	
	void getGender(char gen) {
		System.out.println("Studnet Gender is :"+gen);
	}

}
