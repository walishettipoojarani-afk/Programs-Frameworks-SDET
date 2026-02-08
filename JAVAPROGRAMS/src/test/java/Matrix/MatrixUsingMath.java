package Matrix;

public class MatrixUsingMath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int n=3, m=4;
		   int arr[][] = new int[n][m];
		   for(int i=0; i<n; i++)
		   {
		       for(int j=0; j<m; j++)
		       {
		           arr[i][j] = (int)(Math.random() * 10);
		       }
		   }
		   for(int a[] : arr)
		   {
		       for(int b : a)
		       {
		           System.out.print(b + " ");
		       }
		       System.out.println();
		   }
	}

}
