package Iterface;

interface Calc
{
	int add(int a, int b);
}

public class LambdaWith2parameters 
{
	public static void main(String[] args) 
	{
		Calc c = new Calc()
		{
			public int add(int a, int b)
			{
				return a+b;
			}
		};
		int result = c.add(4, 9);
		System.out.println("method result: " + result);
		
		//Lambda expression
		Calc c1 = (a,b) -> a+b; 
		int res = c1.add(41, 9);
		System.out.println("lambda result: " + res);
	}
}
