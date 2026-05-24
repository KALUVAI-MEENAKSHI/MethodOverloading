package com.methodOverriding;

class Shape{
	public void draw() {
		System.out.println("Drawing shape");
	}
}
class Circle extends Shape{
	public void draw() {
		System.out.println("Drawing Circle");
	}
}
class Square extends Shape{
	public void draw() {
		System.out.println("Drawing Square");
	}
}
public class Draw {

	public static void main(String[] args) {
		   Shape[] shapes = new Shape[2];

	        shapes[0] = new Circle();
	        shapes[1] = new Square();

	        // Runtime polymorphism
	        for (Shape s : shapes) {
	            s.draw();
	        }
				
		

	}

}
