package Matrix;

public class SmallBigNuminMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("Program begins...");
	        int a[][]={{5,11,1112},{3897,-1,77},{5,2,160}};
	        int column=0;
	        int temp=a[0][0];
	        for(int i=0; i<a.length;i++)
	        {
	            for(int j=0; j<a[0].length;j++)
	            {
	               System.out.print("\t"+a[i][j]);
	               if(a[i][j]<temp)
	                {
	                   temp=a[i][j];
	                   column=j;
	                } 
	            }
	            System.out.println("");
	        }
	        System.out.println("Column no. which having smallest number: "+ column);
	        System.out.println("Smallest number in the row is: "+temp);
	        int b=a[0][column];
	        for(int k=0; k<a.length;k++)
	        {
	            for(int l=0; l<a[0].length;l++)
	            {
	                if(a[k][l]>b)
	                {
	                    b=a[k][l];
	                }
	            }    
	        }
	        System.out.println("What is the biggest number in the matrix?? " + b);
	        
	}

}
