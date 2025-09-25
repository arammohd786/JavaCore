import java.util.*;
public class LargestSmaller {
	public static int search(int a[]) {
		int largest = Integer.MIN_VALUE;
		int smallest = Integer.MAX_VALUE;
		for(int i = 0 ; i<a.length ;i++) {
			if(largest < a[i]) {
				largest = a[i];
			}
			if(smallest > a[i]) {
				smallest = a[i];
			}
		}
		System.out.println("Smallest value is : " + smallest);
		return largest;
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array : ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		System.out.println("Enter the element of Array : ");
		for(int i = 0 ;i < a.length ; i++) {
			a[i] = sc.nextInt();
			
			}
		
		int b = search(a);
		
		System.out.println("Largest value is : " + b);
	}

}
