package JAVAPrograms.JavaPrograms;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 9;
		for(int i=2; i<n; i++)
		{
			if(n%i==0)
			{
				System.out.println(n + "not a prime number");
				return;
			}
		}
		System.out.println(n + "prime number");
	}

}
/*      int n =97;
		boolean prime = false;
		for(int i=2; i<n; i++)
		{
		    if(n!=1 && n%i==0)
		    {
		        prime = true;
		        break;
		    }
		}
		if(prime)
		{
		    System.out.println("Not a prime number");
		}
		else
		{
		    System.out.println("prime number");
		}
 */
/* Functionality of return in this code
		Iterating through potential factors: The for loop iterates through integers i starting from 2 up to num - 1.
		Checking for a non-prime factor: The if (num != 1 && num % i == 0) condition checks if the number num is divisible by i with no remainder. If it is, i is a factor of num, and therefore num cannot be a prime number.
		Early exit with return: When the condition is met (e.g., 9 % 3 == 0 is true), the System.out.println("Its not a prime number"); line is executed. The next line is return;.
		Terminates the entire method: The return; statement immediately halts the execution of the entire main method, causing the program to terminate. It prevents any further code in the method from running, including the System.out.println("Its a prime number"); statement that comes after the loop. 
		How it works with num = 9
		Loop starts: i is 2. 9 % 2 is not 0, so the if condition is false.
		Next iteration: i is 3. 9 % 3 is 0, so the if condition is true.
		if block executes: The program prints "Its not a prime number".
		return is reached: The return; statement is executed.
		Control flow is terminated: The program exits the main method. No more code is run. 
		Where control passes after return
		In this case, since the return statement is in the main method, program control passes to the Java Virtual Machine (JVM), which then terminates the application entirely. 
		If this main method had been called by another method (which is not possible for main but is for any other method), the control would have returned to the line of code immediately following the method call. 
*/