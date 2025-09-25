import java.util.*;
public class LinearSearch {
	public static int search(int a[],int b) {
		for(int i = 0 ; i < a.length ; i++) {
			if(b == a[i]) {
				return i;
				
			}
		}
		
		return -1;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array :");
		
		int n = sc.nextInt();
		
		int a[] = new int[n];
		
		System.out.println("Enter the elements of Array :");
		
		for(int i = 0 ; i < a.length ; i++) {
			a[i] = sc.nextInt();
			}
		System.out.println("Enter the key to find : ");
		int b = sc.nextInt();
		
		int index = search(a,b);
		
		if(index == -1) {
			System.out.println("Not Found...!");
		}
		else {
			System.out.print("The key is found at index : " + index);
		}

	}

}
