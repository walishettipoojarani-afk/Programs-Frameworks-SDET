package Patterns;

public class PyramidPattern4 
{

	public static void main(String[] args) 
	{
		int rows=5;
		int k=1;
		for(int i=rows;i>0;i--)
		{
			for(int j=1;j<=i*2;j++)
			{
				System.out.print(" ");
			}
			for(int m=1;m<=k;m++)
			{
				System.out.print(m+" ");
			}
			for(int n=k-1;n>=1;n--)
			{
				System.out.print(n+" ");
			}
			System.out.println();
			k++;
		}
	}

}
