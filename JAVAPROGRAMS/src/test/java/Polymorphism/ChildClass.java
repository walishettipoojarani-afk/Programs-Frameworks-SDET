package Polymorphism;

public class ChildClass extends ParentClass
{
	
		public void show()
		{
			System.out.println("show from child class");
		}
		public void show(String show)
		{
			System.out.println("String show from child class");
		}
		public void show(int show)
		{
			System.out.println("int show from shild class");
		}

	public static void main(String[] args)
	{
		ChildClass c = new ChildClass();
		c.show();
		c.show(1);
		c.show("Show");
		c.shower();
	}

}
