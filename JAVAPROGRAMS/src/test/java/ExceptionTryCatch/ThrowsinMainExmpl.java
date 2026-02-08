package ExceptionTryCatch;

class p 
{
	public void go() throws Exception
	{
		int s = 0, d=2;
		int f = d/s;
		System.out.println("want to print it");
	}
}
public class ThrowsinMainExmpl 
{

	public static void main(String[] args) throws Exception 
	{
		p obj = new p();
		obj.go();

	}

}
