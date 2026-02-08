package JAVAPrograms.JavaPrograms;

public class FinalKeyword 
{

	public static void main(String[] args) 
	{
		final int num = 9; 
	//	num = 6; // cannot change value of a final variable
		System.out.println(num);	
		
		final class show
		{
			public void show()
			{
				System.out.println("inside final class");
			}
		}
		
	// class A etends show {} // cannot extend final class
		
		class A
		{
			final void show()
			{
				System.out.println("inside final method");
			}
		}
		class B extends A
		{
	// public void show() // cannot override Final method 
			{
				System.out.println("changing final method");
			}
		}
				
		A obj = new A();
		obj.show();
	}

}
