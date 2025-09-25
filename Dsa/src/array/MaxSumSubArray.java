
package array;
import java.util.*;
public class MaxSumSubArray {
	public static void printsubarray(int a[]) {
		int curr_sum;
		int max_sum = Integer.MIN_VALUE;
		for(int i = 0; i < a.length; i++) {
			for(int j = i; j < a.length ; j++) {
			 curr_sum = 0;
				for(int k = i; k <= j; k++) {
				     curr_sum = curr_sum + a[k];
				}
				System.out.println(curr_sum);
				if(curr_sum > max_sum) {
					max_sum = curr_sum;
				}
			}
		}
		System.out.println("Max sum sub array : " + max_sum);
		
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
	
   System.out.println();
   
	
	
	
	}

}
