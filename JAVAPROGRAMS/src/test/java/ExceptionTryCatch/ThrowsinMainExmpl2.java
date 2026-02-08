package ExceptionTryCatch;

class J 
{
	public void go() throws Exception
	{
		int s = 0, d=2;
		int f = d/s;
//below will not print bcoz f=d/s will throw error so it will directly go to catch block
		System.out.println("want to print it");
	}
}
public class ThrowsinMainExmpl2 
{
	static 
	{
		System.out.println("it will print coz static methhod will b called when obj created");
	}
	public static void main(String[] args)  
	{
		J obj = new J();
		try {
		obj.go();
		} catch (Exception e) {
		 e.printStackTrace();//it will give exception details in console
		}

	}

}
