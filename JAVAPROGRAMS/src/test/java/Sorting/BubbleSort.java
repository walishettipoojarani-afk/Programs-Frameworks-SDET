package Sorting;

public class BubbleSort 
{

	public static void main(String[] args) 
	{
		int h,i,j,k;
		int a[] = {2,6,0,7,1,9,9,1,3,0,0,8};
		System.out.println("Length of an Array: " + a.length);	
		System.out.println("Before sorting the Array:");
		for(k=0; k<a.length; k++)
		{
			System.out.println(a[k]);
		}
		
		for(h=0; h<a.length; h++)
		{
			for(i=0; i<a.length-1; i++)
			{
				if(a[i]>a[i+1])
				{
					a[i] = a[i] + a[i+1];
					a[i+1] = a[i] - a[i+1];
					a[i] = a[i] - a[i+1];
				}
			}
		}
		System.out.println("After sorting the Array:");
		for(j=0; j<a.length; j++)
		{
			System.out.println(a[j]);
		}
	}

}
