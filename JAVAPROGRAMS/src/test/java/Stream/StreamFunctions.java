package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamFunctions 
{

	public static void main(String[] args)
	{
		List<Integer> numbers = Arrays.asList(26,30,19,91,46);	
		/*Stream<Integer> s1 = numbers.stream();
		//s1.forEach(s -> System.out.println(s)); //s1 is used to print the elements present in list
		Stream<Integer> s2 = s1.filter(n -> n%2==0); //this gives error coz s1 being used 2nd time
		Stream<Integer> s3 = s2.map(n -> n*2);
		s3.forEach(s -> System.out.println(s));*/
		
	//simple way to use stream 
		//int result = numbers.stream().filter(n -> n%2==0).map(n -> n*2).reduce(0,(c,e) -> c+e);
		//System.out.println(result);
		
	//get sorted values after filtering
		Stream<Integer> sortedValues = numbers.stream().filter(n -> n%2==0).sorted();
		sortedValues.forEach(n -> System.out.println(n));
	}

}
