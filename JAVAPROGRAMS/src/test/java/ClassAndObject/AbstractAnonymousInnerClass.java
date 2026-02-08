package ClassAndObject;

abstract class Anony
{
	public abstract void show();
	public abstract void config();
}
public class AbstractAnonymousInnerClass {

	public static void main(String[] args)
	{
		Anony obj = new Anony()
		{
			public void show()
			{
				System.out.println("inside inner method show");
			}
			public void config()
			{
				System.out.println("inside inner method config");
			}
		};
		obj.show();
		obj.config();
	}

}
