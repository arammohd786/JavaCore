package shorting;
import java.util.Scanner;

public class CountingSort {
	
	public static void countingSort(int a[]) {
			int largest = Integer.MIN_VALUE;
			for(int i = 0 ; i < a.length ; i++) {
				largest = Math.max(largest, a[i]);
			}
			int count[] = new int[largest+1];
			for(int i = 0 ; i < a.length ; i++ ) {
				count[a[i]]++;
			}
			int j=0;
			for(int i = 0 ; i < count.length ; i++ ) {
				while(count[i] > 0 ) {
					a[j] = i;
					j++;
					count[i]--;
				}
			}
			System.out.print("Sorted Array : ");
			for(int i : a) {
				System.out.print(i + " " );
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
		for(int i : a) {
			System.out.print(i + " " );
		}
		System.out.println();
		countingSort(a);
		}
}
		
		

	


