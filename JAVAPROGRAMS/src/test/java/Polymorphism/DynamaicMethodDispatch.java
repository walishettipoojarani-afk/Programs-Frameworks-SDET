package Polymorphism;

class parent
{
	public void show()
	{
		System.out.println("In parent class");
	}
}
	class child extends parent
	{
		public void show()
		{
			System.out.println("In child class");
		}
	}
	class superchild extends parent
	{
		public void show()
		{
			System.out.println("In superchild class");
		}
		public void show1()
		{
			System.out.println("In superchild show1 method");
		}
	}

public class DynamaicMethodDispatch
{
	public static void main(String[] args) 
	{
		parent p = new child();
		p.show();
		p = new child();
		p.show();
		p = new superchild();
		p.show();

	}

}

 