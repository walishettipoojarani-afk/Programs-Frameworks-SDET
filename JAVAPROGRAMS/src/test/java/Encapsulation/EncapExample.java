package Encapsulation;

public class EncapExample 
{

	public static void main(String[] args) 
	{
		EncapClass ec = new EncapClass();
		System.out.println(ec.getName());
		System.out.println(ec.getAge(34));
		System.out.println(ec.getGender());
		System.out.println(ec.getSalary(1200));
	}

}
