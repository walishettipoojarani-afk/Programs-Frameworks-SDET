package CollectionAPIorFramework;

import java.util.HashSet;
import java.util.Set;

public class SetInterfaceHashSet 
{
	public static void main(String[] args) 
	{
//Set will not give values in sorted format and it wont support index concept
		Set<Integer> s = new HashSet<Integer>();
//HashSet supports unique values Stores randomly
		s.add(2);
		s.add(7);
		s.add(0);
		s.add(5);
		s.add(17);
		s.add(2); //even if duplicate is present but it will be ignored
		System.out.println(s);
	}
}
