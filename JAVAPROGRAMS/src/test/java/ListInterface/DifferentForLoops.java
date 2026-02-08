package ListInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class DifferentForLoops
{

	public static void main(String[] args)
	{
		List<Integer> nums = Arrays.asList(2,7,50,3,6,12,82,4);
	//normal for loop
		/*for(int i=0;i<nums.size();i++)
		{
			System.out.println("Normal For Loop: " + nums.get(i));
		}*/
	//enhanced for loop
		/*for(int n : nums)
		{
			System.out.println("Enhanced For Loop: " + n);
		}*/
	//forEach() method is a part of List Interface - Iterable Interface 
	//forEach will accept Consumer interface
		Consumer<Integer> con = new Consumer<Integer>()
		{
			public void accept(Integer nums) 
			{
				System.out.println(nums);
			}
		};
		nums.forEach(con);
	//Consumer is a Functional interface so added lambda expression
	//below is a short form of consumer interface object creation with anonymous class	
	nums.forEach(num -> System.out.println(num));
	}

}
