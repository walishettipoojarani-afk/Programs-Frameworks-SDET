package CollectionAPIorFramework;
import java.util.ArrayList;
import java.util.Collection;

public class CollectionInterfaceArrayList
{
	public static void main(String[] args) 
	{
	//here mentioning Collection and ArrayList will accept String values
		Collection<String> c = new ArrayList<String>(); //collection has no index concept
		c.add("Age");
		c.add("Name");
	//here mentioning Collection and ArrayList will accept String values
		Collection<Integer> c1 = new ArrayList<Integer>();
		c1.add(234);
		c1.add(654);
		System.out.println(c);
		System.out.println(c1);
	//Below is to print numbers in single line not in array list
		Collection<Integer> nums = new ArrayList<Integer>();
		nums.add(5);
		nums.add(7);
		nums.add(2);
		nums.add(0);
		nums.add(32);
		for(int n : nums)
		System.out.println(n);
	}
}
