package com.langfundamentals;

public class Student1 {

	Integer studentId;
	String studentName;
	Character gender;
	static String branchName;
	static String collegeName;

	void display() {

		System.out.println("Student Name :" + studentId);
		System.out.println("Studnet Name :" + studentName);
		System.out.println("Studnet Name :" + gender);
		System.out.println("Studnet Name :" + branchName);
		System.out.println("Studnet Name :" + collegeName);

	}

	public static void main(String[] args) {

		branchName = "Computer Science";
		collegeName = "MGM";

		Student1 s1 = new Student1();

		System.out.println("***********First Student Details***********");
		s1.studentId = 101;
		s1.studentName = "Vaibhavi";
		s1.gender = 'F';

		s1.display();
       
		Student1 s2 = new Student1();
		
		System.out.println("***********Second Student Details***********");
		s2.studentId = 102;
		s2.studentName = "Priya";
		s2.gender = 'F';

		s2.display();

	}

}
