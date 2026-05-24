package com.methodOverriding;

 class Per {
	 protected void display() {
		 System.out.println("I am a Person");
	 }
}
 
 class Student extends Per {
	 public void display() {
		 System.out.println("Iam a student");
	 }
 }
public class Person {

	public static void main(String[] args) {
		Student s=new Student();
		s.display();

	}

}
