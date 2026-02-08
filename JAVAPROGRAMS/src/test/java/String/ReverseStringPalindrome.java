package String;

public class ReverseStringPalindrome
{

	public static void main(String[] args)
	{
		/*String pali = "dot saw i was tood";
		int len=pali.length();
		char[] temp = new char[len];
		char[] arr = new char[len];
		for(int i=0;i<len;i++)
		{
			temp[i]=pali.charAt(i);
		}
		for(int j=0;j<len;j++)
		{
			arr[j]=temp[len-1-j];
		}
		String reverse = new String(arr);
		System.out.println(reverse);*/
	
	
		String pali = "dot saw i was tood";
		int len=pali.length();
		for(int i=len-1;i>=0;i--)
		{
			System.out.print(pali.charAt(i));
		}
		
		//delete the char at index 2
		/*String name = "NAYAN";
		StringBuffer sb = new StringBuffer(name);
		System.out.println(sb.deleteCharAt(2));*/
	}
}
