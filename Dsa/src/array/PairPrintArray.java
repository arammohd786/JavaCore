package array;
import java.util.*;

public class PairPrintArray {
	public static void pairprint(int a[]) {
		int tp = 0;
		for(int i = 0 ; i < a.length; i++) {
			int curr = a[i];
			for(int j =i+1; j < a.length; j++ ) {
				System.out.print("( " + curr + " , " + a[j] +" ) " );
			tp++;//n(n-1)\2
			}
			System.out.println();
		}
		System.out.print("Total no of pair : " + tp);
	}

	public static void main(String[] args) {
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
		pairprint(a);

	}

}
