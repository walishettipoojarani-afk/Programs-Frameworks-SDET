package ClassAndObject;

class Ano
{
	public void show()
	{
		System.out.println("inside class A");
	}
}

public class AnonymousInnerClass 
{

	public static void main(String[] args)
	{
		Ano obj = new Ano()
		{
			public void show()
			{
				System.out.println("inside new method show");
			}
		};
		obj.show();
	}

}
