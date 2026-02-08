package ExceptionTryCatch;


public class TryCatchExmpl 
{
	public static void main(String[] args) 
	{
		int i = 40, j = 8, k = 0, n = 0;
		int m = i/j;
		System.out.println("result: " + m);	
		int[] arr = new int[4];
	// if i write n=j/k; without try catch blocks system will throw arithmeticException
		try //try block will hold many exceptions
		{
			n = j/k;
	//below also will throw error ArrayIndexOutOfBoundException
			System.out.println(arr[5]); 
		}
	//catch block will catch only 1 exception at a time
	//if you want to catch second exception u need to create 2nd catch block
		catch(ArithmeticException e) 
		{
			System.out.println("inside catch block result: " + n);
	//e object will display what exception it caught
			System.out.println("Exception message: " + e); 
		}
	//The ArrayIndexOutOfBoundsException is NOT printing because the program crashes at the 
	//first exception (ArithmeticException from j/k) and never reaches the array access line. 
		catch(ArrayIndexOutOfBoundsException e1)
		{
			System.out.println("Exception message: " + e1);
		}
		System.out.println("Completed the try catch block");
		}
}
