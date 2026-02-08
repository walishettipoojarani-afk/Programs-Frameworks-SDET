package Matrix;

public class Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]=new int[2][5];
        a[0][0]=2;
        a[0][1]=4;
        a[0][2]=5;
        a[0][3]=6;
        a[0][4]=9;
        a[1][0]=3;
        a[1][1]=4;
        a[1][2]=7;
        a[1][3]=8;
        a[1][4]=9;
        for(int i=0; i<a.length;i++)
        {
            for(int j=0; j<a[0].length;j++)
            {
                System.out.print("\t"+a[i][j]);
            }
            System.out.println("");
        }
	}

}
