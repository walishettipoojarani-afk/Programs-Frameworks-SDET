package Inheritance;

class Parent
{
	public Parent()
	{	//super(); in every constructor method by default this super will be called even if we dont mention it..
		System.out.println("Parent class Constructor");
	}
	public Parent(int a)
	{
		System.out.println("Parent class Parameterized Constructor");
	}
}
class Child extends Parent
{
	public Child()
	{	
		System.out.println("Child class Constructor");
	}
	public Child(int a)
	{
		//we use super keyword only when we want to call specific constructor method
		//super(a); //to call superclass parameterised construstor explicitly we hv to mention like this
		System.out.println("Child class Parameterized Constructor");
	}
}

public class ThisAndSuperKeyword 
{
	public static void main(String[] args) 
	{
		Child c = new Child();
		Child c1 = new Child(5);
	}
}
