package shorting;

import java.util.Scanner;

public class InsertonSort {
	public static void insertion(int a[]) {
		
		for(int i = 1 ; i < a.length ; i ++ ) {
			int j = i;
			while(j > 0 && a[j-1] > a[j]) {
				int temp = a[j-1];
				a[j-1] = a[j];
				a[j] = temp;
				j--;
			}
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
		
		insertion(a);
		

	}

}
