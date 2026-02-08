package CollectionAPIorFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorIntegerExmpl
{
	public static void main(String[] args) 
	{
		List<Integer> nums = new ArrayList<>();
		nums.add(53);
		nums.add(21);
		nums.add(16);
		nums.add(70);
		nums.add(39);
		nums.add(25);
		Collections.sort(nums);
		System.out.println(nums);
	//i want to sort the numbers with last digit
	//this is object creation for Comparator interface
		Comparator<Integer> com = new Comparator<Integer>() 
		{
	//im implementing interface in an anonymous class as directly calling compare method
	//comparator has compare method to implement
			public int compare(Integer i, Integer j)
			{
				if(i%10 > j%10)
					return 1;
				else 
					return -1;
			}
		};
		Collections.sort(nums,com);	
		System.out.println("After sorting with last digit:" + nums);
	}
}
