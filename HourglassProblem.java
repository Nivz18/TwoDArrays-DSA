package twodarray;

import java.util.Scanner;

public class HourglassProblem {
public static int counthg(int a[][],int n) {
	int count=0;
	for(int i=0;i<n;i++) {
		for(int j=0;j<n;j++) {
			if((i+1)<n && (j+1)<n && (i-1)>=0 && (j-1)>=0 &&  a[i][j]!=0 && a[i+1][j]!=0
	&& a[i+1][j-1]!=0 && a[i+1][j+1]!=0 && a[i-1][j-1]!=0 && a[i-1][j]!=0 && a[i-1][j+1]!=0) {
				count++;
			}
		}
	}
	return count;
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of matrix : ");
		int n=sc.nextInt();
		int a[][]=new int[n][n];
		System.out.println("Enter the elements : ");
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		int ans=counthg(a,n);
		System.out.println("Total Hour Glass possible ="+ans);

	}

}
