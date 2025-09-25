package array;

import java.util.Scanner;

public class ShortedOrNot {
	
	public static boolean check(int a[]) {
		boolean flag = true;
		for(int i = 0 ; i < a.length-1; i++ ) {
			if (a[i+1] < a[i]) {
			 flag = false;
			}
		}
		return flag;

		
}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the sieze of array : ");
		int n = sc.nextInt();
		
		int a[] = new int [n];
		System.out.println("Enter the elements : ");
		for (int i = 0 ; i < a.length ; i++) {
			a[i] = sc.nextInt();
		}
		System.out.println("Entered elements are : ");
		for (int i = 0 ; i < a.length ; i++) {
			System.out.print(a[i] + " ");
		}
		System.out.println();
		
		boolean b = check(a);
		System.out.println(b);
		

	}

}
