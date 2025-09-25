//Take an array of numbers as input and check if it is an array sorted in ascending order.
import java.util.*;
public class ArrayEx2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter the Size of Array : ");
		int size = sc.nextInt();
		int a[] = new int[size];
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
		}
		
		boolean b =true;
		for(int i=0 ;i<a.length-1;i++) {
			if(a[i] > a[i+1]) {
				b=false;
			}
		}
		
		if(b) {
			System.out.println("Array is sorted in Take an array of numbers as input and check if it is an array sorted in ascending order.Ascending order");
		}
		else {
			System.out.println("Array is not sorted");
		}
	
		
	}

}
