package Iterface;

interface D
{
	void limit(int l);
}
public class LambdaWithParamerisedMethod 
{
	public static void main(String[] args)
	{
		D d = new D()
		{
			public void limit(int l)
			{
			System.out.println("limit is: " + l);
			}
		};
		d.limit(500);
		
		//not introducing lambda expression
		D obj = (int l) -> System.out.println("Lambda limit is: " + l); 
		obj.limit(1000);
		//D obj = (l) -> System.out.println("Lambda limit is: " + l); //also works
		//D obj = l -> System.out.println("Lambda limit is: " + l); //also works
	}
}
