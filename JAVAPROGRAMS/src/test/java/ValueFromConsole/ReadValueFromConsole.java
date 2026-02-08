package ValueFromConsole;

import java.util.Scanner;

public class ReadValueFromConsole 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num");
		int num = sc.nextInt(); //Reads number but leaves "\n" in buffer
//String name = sc.nextLine(); //Reads the leftover "\n" instead of waiting!
//Consume the leftover newline
//(if we dont use below line then *String name=sc.nextLine();*wont accept value from console)
        sc.nextLine();  // This absorbs the "\n" 
		System.out.println("Enter the name");
//String name = sc.next(); //reads only till space (exmaple qwerty poiu - output -> qwerty)
		String name = sc.nextLine();
		System.out.println("Given value of Num: " + num);
		System.out.println("Given value of Name: " + name);
	}
}
