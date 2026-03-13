package twodarray;

import java.util.Scanner;

public class spiralprint {
	public static void spiralPrint(int matrix[][]){
		if(matrix.length==0){
            return;
        }
		int row_start=0;
        int row_end=matrix.length-1;
        int col_start=0;
        int col_end=matrix[0].length-1;
        int count=0;
        
        while(count<(matrix.length*matrix[0].length))
        {
            for(int i=col_start;i<=col_end;i++)
            {
                System.out.print(matrix[row_start][i]+" ");
                count++;
            }
            row_start++;
            
             for(int i=row_start;i<=row_end;i++)
            {
                System.out.print(matrix[i][col_end]+" ");
                count++;
            }
            col_end--;
            
             for(int i=col_end;i>=col_start;i--)
            {
                System.out.print(matrix[row_end][i]+" ");
                count++;
            }
            row_end--;
               for(int i=row_end;i>=row_start;i--)
            {
                System.out.print(matrix[i][col_start]+" ");
                count++;
            }
           
            col_start++;
        }
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of rows and columns");
		int r=sc.nextInt();
		int c=sc.nextInt();
		int a[][]=new int[r][c];
		for(int i=0;i<r;i++) {
			System.out.println("Enter the elements of "+(i+1)+" row");
		
			for(int j=0;j<c;j++) {
				a[i][j]=sc.nextInt();
		}
		}
		 spiralPrint(a);
	}

}
