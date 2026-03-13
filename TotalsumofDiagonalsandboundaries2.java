package twodarray;

import java.util.Scanner;

public class TotalsumofDiagonalsandboundaries2 {
	//boundary sum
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
	//first diagonal sum
	public static int fdsum(int mat[][]) {
		if(mat.length==0) {
			return 0;
		}
		int sum=0;
		for(int i=1;i<=mat.length-1-1;i++) {
			sum+=mat[i][i];
		}
		return sum;
	}
	//second diagonal
	public static int sdsum(int mat[][]) {
		if(mat.length==0) {
			return 0;
		}
		int sum=0;
		for(int i=1,j=mat.length-1-1;i<=mat.length-1-1 && j>=1;i++,j--) {
			if(i!=j) {
				sum+=mat[i][i];
			}
		}
		return sum;
	}
	public static int totalSum(int mat[][]) {
		return sdsum(mat)+fdsum(mat)+bsum(mat);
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
		int ans=totalSum(mat);
		System.out.println(ans);

	}

}
