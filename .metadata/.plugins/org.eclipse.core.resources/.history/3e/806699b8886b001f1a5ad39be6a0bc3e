
package array;
import java.util.*;
public class SubArray {
	public static void printsubarray(int a[]) {
		for(int i = 0; i < a.length; i++) {
			for(int j = i; j < a.length ; j++) {
				for(int k = i; k <= j; k++) {
					System.out.print(a[k] + "  " );
				}
				System.out.println();
			}
			System.out.println();
		}
		
	}
	public static void main(String args[]) {
		
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter the size of array :  ");
	int n = sc.nextInt();
	
	int a[] = new int[n];
	System.out.println("Enter the elements of array : ");
	for(int i = 0 ; i < a.length ; i++) {
		a[i] = sc.nextInt();
	}
	System.out.print("Entered array :  ");
	for(int i = 0 ; i < a.length ; i++) {
	System.out.print(a[i] + " ");
	}
	System.out.println();
	printsubarray(a);
	
	
	
	}

}
