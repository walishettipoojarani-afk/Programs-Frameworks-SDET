package ClassAndObject;

	class A
	{
		int a=5;
		public void show()
		{
			System.out.println("value of a is " + a);
		}
		class b
		{
			public void show()
			{
				System.out.println("inside inner class");
			}
		}
	}
public class InnerClass 
{
	public static void main(String[] args) 
	{
		A obj = new A();
		obj.show();
		//B obj1 = new B(); // cannot call object for inner class directly
		A.b obj1 = obj.new b();
		obj1.show();
	}
}
