package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Introduction 
{

	public static void main(String[] args)
	{
		List<Integer> nums = Arrays.asList(2,7,9,4,8);
		Stream<Integer> s = nums.stream();
//Lambda expression's parameter nums cannot redeclare another local variable defined in an enclosing scope. 
		//s.forEach(nums -> System.out.println(nums));
//to print stream values or stream output we use orEach method
		s.forEach(n -> System.out.println(n));
	}

}
