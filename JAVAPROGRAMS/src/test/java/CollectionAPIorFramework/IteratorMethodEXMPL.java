package CollectionAPIorFramework;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class IteratorMethodEXMPL
{

	public static void main(String[] args)
	{
		Set<String> str = new TreeSet<String>();
		str.add("Anar");
		str.add("Apple");
		str.add("Melon");
		str.add("Chikkoo");
		str.add("Papaya");
		str.add("Orange");
		System.out.println(str);
	//Iterator is an interface and all these Lists,sets are implementing 
		Iterator<String> i = str.iterator();
		while(i.hasNext())
			System.out.println(i.next());
	}

}
