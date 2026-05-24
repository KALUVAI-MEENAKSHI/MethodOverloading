package com.methodOverriding;

 class Ani {
	public void makeSound() {
		System.out.println("Animal");
	}
}

  class Dog extends Ani{
	public void makeSound() {
		System.out.println("Bark");
	}
}
    public class Animal{
	public static void main(String[] args) {
		Ani A=new Ani();
		A.makeSound();
		Dog d=new Dog();
		d.makeSound();

	}


	
}
