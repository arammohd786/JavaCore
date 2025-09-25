package shorting;
import java.util.*;

public class SelectionSort {
	public static void selection(int a[]) {
		for(int i = 0 ; i < a.length-1 ; i++) {
			int minPos = i;
			for(int j = i+1 ; j < a.length;j++) {
				if(a[minPos] > a[j]) {
					minPos = j; 
				}
			}
			int temp = a[minPos];
			a[minPos] = a[i];
			a[i] = temp;
		}
		System.out.print("Sorted Array : ");
		for(int i = 0 ; i < a.length ; i++) {
			System.out.print(a[i] + " " );
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of array :");
		int n = sc.nextInt();
		int a[] = new int[n];
		
		System.out.println("Enter elements : ");
		for(int i = 0 ; i < a.length ; i++) {
			a[i] = sc.nextInt();
		}
		System.out.print("Entered Array : ");
		for(int i = 0 ; i < a.length ; i++) {
			System.out.print(a[i] + " " );
		}
		System.out.println();
		
	selection(a);
	
		
			
		

	}

}
