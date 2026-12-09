package com.langfundamentals.methods; 

class Student{
    int sid;
    String sname;
    int rollno;
    int age;
    String gender;
    long mono;
}

public class TestDemo6 { 
	
	
	void getStudentInfo(Student s1) { 
		System.out.println("Student ID : " + s1.sid); 
		System.out.println("Student Name: "+ s1.sname); 
		System.out.println("Student Rollno: "+ s1.rollno); 
		System.out.println("Student Age: "+ s1.age); 
		System.out.println("Student Gender: "+ s1.gender); 
		System.out.println("Student Mono: "+ s1.mono); 
		
		
	}

	public static void main(String[] args) {  
		
		TestDemo6 t1 = new TestDemo6();
		
		Student s1 = new Student();
		
		s1.sid = 101;
		s1.sname = "Shyam";
		s1.rollno = 10;
		s1.age = 24;
		s1.gender = "male";
		s1.mono = 1027735668;
		
		t1.getStudentInfo(s1);
          
	}

}
