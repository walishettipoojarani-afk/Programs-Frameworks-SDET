package CollectionAPIorFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorStringExmpl 
{
	public static void main(String[] args) 
	{
		List<String> str = new ArrayList<>();
		str.add("Chikkoo");
		str.add("Kiwi");
		str.add("Papaya");
		str.add("Pomogranate");
		str.add("Apple");
		str.add("Watermelon");
		str.add("Pineapple");
	//if any string starts with small letter will b sorted at last
		str.add("banana");
		Collections.sort(str);
		System.out.println(str);
	//logic: compare strings with its length and sort with size of the string length
		Comparator<String> fruits = new Comparator<String>()
		{
			public int compare(String i, String j)
			{
				if(i.length() > j.length())
					return 1;
				else
					return -1;
			}
		};
		Collections.sort(str,fruits);
		System.out.println("After sorting with size of string length: " + str);
	}
}
