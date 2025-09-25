//finding an element in 2D array.
import java.util.*;
public class Array2DEx2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter the Size of row : ");
		int n = sc.nextInt();
		System.out.print("Enter the size of column : " );
		int m = sc.nextInt();
		int a[][] = new int[n][m];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				a[i][j]=sc.nextInt();	
			}
			System.out.println();
			
		}
	    System.out.print("Enter the number to find : ");
	    int x =sc.nextInt();
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(a[i][j] == x ) {
					System.out.println("Element " + x + " at location "+"("+(i+1)+" , " +(j+1)+")");
					break;
					
				}
				
				
			}
			System.out.println();
			
		}
		
		
		
	
	
		
	}

}
