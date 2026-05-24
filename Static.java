package com.methodOverriding;

class Parent{
	public static void print() {
		System.out.println("Parent");
	}
}
class Child extends Parent{
	public static void print() {
		System.out.println("Child");
	}
}
public class Static {

	public static void main(String[] args) {
	   Parent p=new Parent();
	   p.print();
	   Child c=new Child();
	   c.print();

	}

}
