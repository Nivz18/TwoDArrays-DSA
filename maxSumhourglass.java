package twodarray;

import java.util.Scanner;
//refer to hackerrank
public class maxSumhourglass {
public static int sum(int a[][]) {
	int maxsum=Integer.MIN_VALUE;
	for(int i=0;i<4;i++) {
		for(int j=0;j<4;j++) {
			int sum=(a[i][j]+a[i][j+1]+a[i][j+2]) + //upper part
					(a[i+1][j+1])+ //middle part
					(a[i+2][j]+a[i+2][j+1]+a[i+2][j+2]);//bottom part
			if(sum>maxsum) {
				maxsum=sum;
			}
		}
	}
	return maxsum;
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[][]=new int[6][6];
System.out.println("Enter the elemnts of array ");
for(int i=0;i<6;i++) {
	for(int j=0;j<6;j++) {
		a[i][j]=sc.nextInt();
	}
}
System.out.println(sum(a));
	}

}
