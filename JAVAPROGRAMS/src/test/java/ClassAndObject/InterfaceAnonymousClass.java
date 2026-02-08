package ClassAndObject;

interface data
{
	void bigData();
}
public class InterfaceAnonymousClass 
{

	public static void main(String[] args) 
	{
		data d = new data()
		{
			public void bigData()
			{
				System.out.println("Interface Anonymous class");
			}
		};
		d.bigData();
	}

}
