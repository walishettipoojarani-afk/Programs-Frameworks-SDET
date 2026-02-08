package String;

import java.util.Arrays;

public class SplitString 
{

	public static void main(String[] args) 
	{
		String name = "  qwertyummmnn @ Poiuy! vbNM ";
		System.out.println(Arrays.toString(name.split("!")));
		System.out.println(Arrays.toString(name.split("@", 3)));
		System.out.println(name.trim());

	}

}
