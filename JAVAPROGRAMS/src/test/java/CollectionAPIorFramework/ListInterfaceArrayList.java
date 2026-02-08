package CollectionAPIorFramework;

import java.util.ArrayList;
import java.util.List;

public class ListInterfaceArrayList 
{
	public static void main(String[] args) 
	{
//List<E> is an interface
		List<Integer> numbers = new ArrayList<Integer>(); //List supports index concepts
		numbers.add(2);
		numbers.add(7);
		numbers.add(0);
		numbers.add(3);
		numbers.add(5);
		numbers.add(3); //ArrayList accepts duplicate values
		System.out.println(numbers);
		System.out.println("4th Index Value: "+numbers.get(4));//prints value present in index 4
		System.out.println("Index value: "+numbers.indexOf(3));//prints index of value
//even though 3 is present twice in ArrayList still it prints 1st index value
		for(int n : numbers)
			System.out.println(n); //prints numbers one after one in single line
	}
}
