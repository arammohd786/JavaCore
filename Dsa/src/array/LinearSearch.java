package array;
import java.util.*;
public class LinearSearch {
	public static int search(int arr[], int b) {
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] == b) { 
				return i;
			}
		}
		return -1;
		
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a[] = new int[5];
		System.out.print("Enter the array : ");
		for(int i = 0; i<a.length; i++) {
			a[i] = sc.nextInt();
		}
		for(int i =0; i<a.length;i++) {
			System.out.print(a[i] + " ");
		}
		System.out.println();
		System.out.print("Enter the number to find :");
		int b = sc.nextInt();
		 
		int index = search(a,b);
		if(index==-1) {
			System.out.println("Number is not exists...!");
		}else {
			System.out.print(b + " at index : " + index);
		}
		
		
		
	}

}
