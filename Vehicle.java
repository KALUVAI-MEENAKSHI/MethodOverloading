package com.methodOverriding;

class Vehi{
	public void start() {
		System.out.println("Vehicle Started");
	}
}
class Car extends Vehi {
	public void start() {
		System.out.println("Car has started");
	}
}
public class Vehicle {
	

	public static void main(String[] args) {
		Vehi vh=new Vehi();
		vh.start();
		Car c=new Car();
		c.start();
		Vehi v=new Car();
		v.start();
		

	}

}
