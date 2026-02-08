package JAVAPrograms.JavaPrograms;

public class Palindrome {

	public static void main(String[] args) {
		int num = 5665;
		int onum = num;
		int rev = 0;
		while(num!=0)
		{
			int temp=num%10;
			rev = rev*10+temp;
			num=num/10;
		}
		System.out.println(rev);
		if(onum==rev)
		{
			System.out.println("it is Palindrome");
		}
		else
		{
			System.out.println("it is not a Palindrome");
		}
	}

}
