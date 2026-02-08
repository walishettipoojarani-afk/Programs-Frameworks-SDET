package String;

public class ReplaceAndReplacAll 
{

	public static void main(String[] args) 
	{
		String name = "  qwertyummmnn @ Poiuy! vbNM ";
		System.out.println(name.replace("@", "&"));
		System.out.println(name.replaceAll("m", "*"));
		String str = "apple apple123banana apple456ananas";;
		System.out.println(str.replace("apple\\d+", "orange"));
		System.out.println(str.replaceAll("apple\\d+", "orange"));
	}
}
