package Inheritance;

public class ChildClass extends ParentClass
{
	public ChildClass()
	{
		ParentClass p = new ParentClass();
		p.dog();
	}
	public void sparrow() 
	{
		System.out.println("Child class Sprarrow");
	}
	public void dog()
	{
		System.out.println("Child class dog");
	}
	public void cat()
	{
		System.out.println("Child class cat");
	}
	public static void main(String[] args) 
	{
		ChildClass c = new ChildClass();
		c.sparrow();
		c.dog();
		c.cat();
	}

}
