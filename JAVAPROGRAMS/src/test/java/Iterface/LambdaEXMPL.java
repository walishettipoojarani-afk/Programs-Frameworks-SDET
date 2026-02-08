package Iterface;

@FunctionalInterface //this annotation wont allow to add multiple methods inside E interface
interface E
{
	void demo();
}
public class LambdaEXMPL
{
	public static void main(String[] args) 
	{
		E obj = new E() //instantiating interface E (creating object for interface E)
		{
			public void demo()
			{
				System.out.println("in demo method");
			}
		};
		obj.demo();
		
		//Introducing lambda expression now
		// () -> is equals to new E() { public void demo()
		//as it is having only 1 line to execute so removed curly braces
		E obj1 = () -> System.out.println("in demo method with the help of lambda expression");
		obj1.demo();
	}
}
