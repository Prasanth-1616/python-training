//multi dimensional array 
import java.util.Scanner;
class z{
	public static void main(String[] args){
		int a[][]=new int[4][4];
		Scanner s=new  Scanner(System.in);
		System.out.println("enter array values:");
			for(int i=0;i<4;i++){
				for(int j=0;j<4;j++){
					a[i][j]=s.nextInt();
					}
					}
			System.out.println("array values:");
			for(int i=0;i<4;i++){
				for(int j=0;j<4;j++){
				System.out.print(a[i][j]+" ");
					}
				System.out.println();
			}
	}
}
