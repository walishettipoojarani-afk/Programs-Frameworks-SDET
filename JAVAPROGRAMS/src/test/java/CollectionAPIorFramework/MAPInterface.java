package CollectionAPIorFramework;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MAPInterface 
{
	public static void main(String[] args)
	{
		Map<String,Integer> stud = new HashMap<>();
		stud.put("ABC", 46);
		stud.put("DEF", 68);
		stud.put("GHI", 52);
		stud.put("JKL", 38);
		stud.put("MNO", 73);
		stud.put("GHI", 88); //Entering duplicate Key it will erase old value not key //GHI=88
		System.out.println(stud);
		
		for(String s : stud.keySet())
		{
			System.out.println(s + " : " + stud.get(s));
		}
		
	}
}
