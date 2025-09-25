package array;
import java.util.*;

public class ReverseArray {
	public static void reverse(int a[]) {
		int first = 0 , last = a.length - 1;
		while(first < last) {
			int temp = a[first];
			a[first] = a[last];
			a[last] = temp;
			
			first ++;
			last --;
		}
		System.out.print("Reversed array is :  ");
		for(int i = 0 ; i < a.length ; i++) {
		System.out.print(a[i] + " ");
		}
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
		reverse(a);
		
		
		}

}
