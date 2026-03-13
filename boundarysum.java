package twodarray;

import java.util.Scanner;

public class boundarysum {
public static int bsum(int mat[][]) {
	if(mat.length==0) {
		return 0;
	}
	int sum=0;
	for(int i=0;i<mat.length;i++) {
		for(int j=0;j<mat[0].length;j++) {
			if(i==0 || i==mat.length-1 || j==0 || j==mat[0].length-1) {
				sum+=mat[i][j];
			}
		}	
	}
	return sum;
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the no of rows");
		int r=sc.nextInt();
		System.out.println("enter the no of columns");
		int c=sc.nextInt();
		int mat[][]=new int[r][c];
		System.out.println("enter the elements of array");
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				mat[i][j]=sc.nextInt();
			}
			
		}
		System.out.println(bsum(mat));

	}

}
