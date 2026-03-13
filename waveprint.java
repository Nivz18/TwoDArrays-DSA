package twodarray;
import java.util.Scanner;

public class waveprint {
public static void print(int a[][]) {
	for(int j=0;j<a[0].length;j++) {
		if(j%2==0) {
			for(int i=0;i<a.length;i++) {
				System.out.print(a[i][j]+" ");
			}
		}else {
			for(int i=a.length-1;i>=0;i--) {
				System.out.print(a[i][j]+" ");
			}
		}
	}
}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of rows and columns");
		int r=sc.nextInt();
		int c=sc.nextInt();
		int a[][]=new int [r][c];
		System.out.println("Enter the elements of array");
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		print(a);

	}

}
