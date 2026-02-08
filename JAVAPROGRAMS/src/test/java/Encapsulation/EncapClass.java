package Encapsulation;

public class EncapClass
{
	private String name="oiuyt";
	private int age;
	protected String gender="Male";
	int salary;
	
	public String getName()
	{
		return name;
	}
	public int getAge(int age)
	{
		return age;
	}
	public String getGender()
	{
		return gender;
	}
	public int getSalary(int salary)
	{
		return salary;
	}
	public void setSalary(int salary)
	{
		this.salary = salary;
	}
}
