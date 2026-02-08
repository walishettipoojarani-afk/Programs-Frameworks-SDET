package String;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) 
	{
		String str = "listen";
		String str1 = "silent";
		char[] arr = str.toCharArray();
		char[] arr1 = str1.toCharArray();
		Arrays.sort(arr);
		Arrays.sort(arr1);
		if(Arrays.equals(arr,arr1))
		{
			System.out.println(str + " and " + str1 + " are Anagram ");
		}
		else
		{
			System.out.println(str + " and " + str1 + " are not Anagram ");
		}
					
	}

}
