package twodarray;
import java.util.Scanner;

public class arraysum2d {
public static void print(int a[][],int r,int c) {
	
	for(int i=0;i<r;i++) {
		int sum=0;
		for(int j=0;j<c;j++) {
			
			sum=sum+a[i][j];
			
		}
		System.out.print(sum+" ");
		
	}
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the no of rows");
		int r=sc.nextInt();
		System.out.println("enter the no of columns");
		int c=sc.nextInt();
		int a[][]=new int[r][c];
		System.out.println("enter the elements of array");
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				a[i][j]=sc.nextInt();
			}
			
		}
		
		
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
			
		
		print( a, r, c);

	}

}
