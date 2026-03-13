package twodarray;

import java.util.Scanner;

public class largestelementinmatrix {
public static void largest(int a[][]) {
	int largest=Integer.MIN_VALUE;
	int rowindex=0;
	int colindex=0;
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[0].length;j++) {
			if(a[i][j]>largest) {
				largest=a[i][j];
				rowindex=i;
				colindex=j;
			}
		}
	}
	System.out.println("Largest element is "+largest+" in "+(rowindex+1)+" row "+" and "+(colindex+1)+" column");
	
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
		largest(a);

	}

}
