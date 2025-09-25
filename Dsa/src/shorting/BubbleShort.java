package shorting;
import java.util.*;
public class BubbleShort {
	public static void Short(int a[]) {
		boolean swap = true;
		for(int turn =0; turn < a.length - 1; turn++){
			
			while(swap) {
				swap = false;
			for(int i = 0; i <= a.length - 2 - turn ; i++ ) {
				if(a[i]>a[i+1]){
					int temp = a[i];
					a[i] = a[i+1];
					a[i+1] = temp;
					swap = true;
				}
				}
			}
		}
		System.out.print("Shorted Array is : ");
		for(int i=0; i<a.length; i++) {
			System.out.print(a[i]+ "  ");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method 
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of an Array : ");
		int n = sc.nextInt();
		int a[] = new int[n];
		System.out.println("Enter the element of Array : ");
		for(int i=0; i<a.length; i++) {
			a[i] =sc.nextInt();
		}
		System.out.print("Enterd Array : ");
		for(int i=0; i<a.length; i++) {
			System.out.print(a[i]+ "  ");
		}
		System.out.println();
		
		Short(a);
		

	}

}
