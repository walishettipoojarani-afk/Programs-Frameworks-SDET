package Constructor;

public class ConstructorEXMPL 
{
	private int age;
	private String name;
	public ConstructorEXMPL() //default constructor
	{
		age = 34;
		name = "qwerty";
	}
	public ConstructorEXMPL(int a, String n) //parameterized constructor
	{
		this.age = a;
		this.name = n;
		//age = a;
		//name = n;	
	}
	public static void main(String[] args)
	{
		ConstructorEXMPL c = new ConstructorEXMPL();
		ConstructorEXMPL c1 = new ConstructorEXMPL(23,"poiuytre");
		System.out.println(c.age + c.name);
		System.out.println(c1.age + c1.name);
	}
	
}
