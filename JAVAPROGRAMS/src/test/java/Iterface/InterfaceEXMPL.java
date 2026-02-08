package Iterface;

interface A
{
	void car();
	void run();
	void show();
}
abstract class B implements A
{
	public abstract void move(); //abstract method declared
	
	public void car()
	{
		System.out.println("car method");
	}
	public void run()
	{
		System.out.println("run method");
	}
}
interface X extends A //1 interface extending another interface
{
	void go();
}

class C extends B implements X //class extends class aswell as implements interface
{
	public void move() //abstarct method declared in class B
	{
		System.out.println("move method");
	}

	public void show() //abstarct method declared in interface A
	{
		System.out.println("show method");
	}
	public void go() //abstarct method declared in interface X
	{
		System.out.println("go method");
	}
}
public class InterfaceEXMPL 
{
	public static void main(String[] args) 
	{
		C obj = new C();
		obj.show();
		obj.car();
		obj.run();
		obj.go();
		obj.move();
	}

}
