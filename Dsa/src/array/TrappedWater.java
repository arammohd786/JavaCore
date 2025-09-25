package array;


import java.util.Scanner;

public class TrappedWater{
	public static int tp(int a[]) {
		int n = a.length;
		// calculate left max bound - array 
		int leftmax[] = new int[n];
		leftmax[0] = a[0];
		for(int i = 1 ; i < a.length ; i++) {
			leftmax[i]= Math.max(a[i],leftmax[i-1]);
		}
		// calculate right max bound - array 
		int rightmax[] = new int[n];
		rightmax[n-1] = a[n-1];
		for(int i = n-2 ; i >= 0; i-- ) {
			rightmax[i] = Math.max(a[i], rightmax[i+1]);
		}
		// loop
		int trappedwater = 0;
		for(int i = 0 ; i < n; i++) {
			int waterlevel = Math.min(leftmax[i],rightmax[i]);
			trappedwater += waterlevel - a[i] ;
			
		}
		return trappedwater;
		
		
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
		System.out.println(tp(a));
		
		
		
	
		
		
		

	}

	
}
