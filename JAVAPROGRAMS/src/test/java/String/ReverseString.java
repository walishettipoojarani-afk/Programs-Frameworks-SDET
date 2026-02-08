package String;

public class ReverseString 
{

	public static void main(String[] args) 
	{
		
		/*String name = new String("MYjava");
		StringBuffer sb = new StringBuffer(name);
		System.out.println(sb.reverse());*/
		
		/*String n = "abcdefghijklmnopqrstuvwxyz";
	    String m = "";
	    char ch;
	    for(int i=0;i<n.length();i++)
	    {
	        ch = n.charAt(i); 
	        m = ch+m;
	    }
	    System.out.println(m);*/
		
		String n= "MYJAVA";
		char[] ch = n.toCharArray();
		for(int i=n.length()-1;i>=0;i--)
		{
			System.out.print(ch[i]);
		}
	}

}
