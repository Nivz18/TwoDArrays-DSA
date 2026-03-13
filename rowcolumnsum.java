package twodarray;
import java.util.Scanner;

public class rowcolumnsum {
public static void  rr(int mat[][]) {
	//checking for row
	int rowmax=Integer.MIN_VALUE;
	int rowindex=0;
	int sum1=0;
	for(int i=0;i<mat.length;i++) {
		for(int j=0;j<mat[0].length;j++) {
			sum1+=mat[i][j];
			if(sum1>rowmax) {
				rowmax=sum1;
				rowindex=i;
			}
		}
		sum1=0;
	}
	//checking for column
	int colmax=Integer.MIN_VALUE;
	int colindex=0;
	int sum2=0;
	for(int j=0;j<mat[0].length;j++) {
		for(int i=0;i<mat.length;i++) {
			sum2+=mat[i][j];
			if(sum2>colmax) {
				colmax=sum2;
				colindex=j;
			}
		}
		sum2=0;
	}
	if(rowmax>=colmax) {
		System.out.println("row "+rowindex+" "+rowmax);
	}else {
		System.out.println("col "+colindex+" "+colmax);
	}
}
	
	
		

public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int r=sc.nextInt();
int c=sc.nextInt();
int mat[][]=new int[r][c];
for(int i=0;i<r;i++) {
	for(int j=0;j<c;j++) {
		mat[i][j]=sc.nextInt();
	}
}
rr(mat);

}
}
