package twodarray;
import java.util.Scanner;

public class rowsum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
System.out.println("enter the number of rows and cols");
int rows=sc.nextInt();
int cols=sc.nextInt();
int largest=Integer.MIN_VALUE;
int a[][]=new int[rows][cols];

for(int i=0;i<rows;i++) {
	System.out.println("enter the elements of " +(i+1)+" row");
	for(int j=0;j<cols;j++) {
		
		a[i][j]=sc.nextInt();
	}
	System.out.println();
}

System.out.println("The 2d array is ");
for(int i=0;i<rows;i++) {
	for(int j=0;j<cols;j++) {
		System.out.print(a[i][j]+" ");
	}
	System.out.println();
}
for(int j=0;j<cols;j++) {
	int sum=0;
	for(int i=0;i<rows;i++) {
		sum+=a[i][j];
	}
	if(sum>largest) {
		largest=sum;
	}
}
System.out.println("Largest column sum is "+largest);

	}
}
