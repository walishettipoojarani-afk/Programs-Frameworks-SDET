package Patterns;

public class PyramidPattern3 
{

	public static void main(String[] args) 
	{
		int rows=5;
		int k=1;
		for(int i=rows;i>0;i--)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(" ");
			}
			for(int m=1;m<=k;m++)
			{
				System.out.print("* ");
			}
			System.out.println();
			k++;
		}

	}

}
