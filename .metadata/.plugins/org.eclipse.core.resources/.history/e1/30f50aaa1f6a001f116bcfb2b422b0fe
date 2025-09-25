package array;
import java.util.*;


public class LargestSmallest {
	
	public static int search(int a[]) {
		int largest = Integer.MIN_VALUE;
		int smallest = Integer.MAX_VALUE;
		for(int i =0; i<a.length;i++) {
			if(largest < a[i] ){
			largest = a[i];	
			}
			if(smallest >a[i]) {
				smallest = a[i];
				System.out.println("Smallest number is : "+ a[i]);
			}
		}
		return largest;
	}
	
	
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		int a[]= new int[5];
		System.out.println("Enter the Array : ");
		for(int i =0; i<a.length;i++) {
			a[i] = sc.nextInt();
			
		}
		for(int i =0; i<a.length;i++) {
			System.out.println(a[i] + " ");
		}
		
		int b = search(a);
		System.out.println("Largest number is : "+ b);
		
		
	}

}
