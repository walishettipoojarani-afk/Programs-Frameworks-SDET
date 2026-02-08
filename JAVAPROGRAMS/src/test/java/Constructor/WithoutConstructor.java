package Constructor;

public class WithoutConstructor {

	private int age;
	private String name;
	public int getAge(int a)
	{
		this.age = a;
		return a;
	}
	public String getName(String n)
	{
		this.name = n;
		return n;
	}
	public static void main(String[] args) 
	{

		WithoutConstructor c = new WithoutConstructor();
		c.getAge(12);
		c.getName("qwerty");
		System.out.println(c.age + c.name);
	}

}
