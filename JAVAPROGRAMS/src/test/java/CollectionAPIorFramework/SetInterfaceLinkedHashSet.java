package CollectionAPIorFramework;

import java.util.LinkedHashSet;
import java.util.Set;

public class SetInterfaceLinkedHashSet {

	public static void main(String[] args) {
	//LinkedHashSet stores values in insertion order
		Set<String> str = new LinkedHashSet<String>();
		str.add("Anar");
		str.add("Apple");
		str.add("Melon");
		str.add("Chikkoo");
		str.add("Papaya");
		str.add("Orange");
		System.out.println(str);
	}

}
