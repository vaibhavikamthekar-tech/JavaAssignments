package com.oops.copy;  

class Student implements Cloneable{ 
	
	String name;
	int id;
	Address address;
	
	public Student(String name, int id, Address address) {
		super();
		this.name = name;  
		this.id = id;
		this .address=address; 
		
 	} 
	
	@Override
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
}
class Address{  
	String city;
	
	public Address(String city) { 
		super();
		this.city =city;
	}
	
}
public class TestShallowCopyDemo1 {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Address a1 = new Address("Hyderabad");
		Student s1 = new Student("Deesha",101,a1);
		
		System.out.println("**************1st object *************");
		System.out.println(s1.name);//Deesha 
		System.out.println(s1.id); //101
		System.out.println(s1.address.city); //Hyderabad
		
		System.out.println("**************Copying 1st object into 2nd obj as it is**************");
		Student s2 = (Student)s1.clone(); 
		System.out.println(s2.name); //Deesha
		System.out.println(s2.id);//101 
		System.out.println(s2.address.city); //Hyderabad 
		
		
		s2.name ="Vinnu";
		s2.id=555;
		s2.address.city="Banglore";  
		
		System.out.println("*************created new data for 2nd object**************");
		System.out.println(s2.name); //Vinnu
		System.out.println(s2.id);//555 
		System.out.println(s2.address.city); //Banglore 
		
		System.out.println("**************calling 1st object again********************"); 
		//here object data get updates only  because object data is sharable but not instance data  
		//because for object data shallow copy is not going create new copy it uses that same shared object 
		//if you changes the second object data its going to applied to first object data(nested object data).its called shallow copy.
		System.out.println(s1.name);//Deesha 
		System.out.println(s1.id); //101
		System.out.println(s1.address.city); //Banglore
   
	}

}
