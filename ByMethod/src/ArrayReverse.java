import java.util.Scanner;

public class ArrayReverse {
	public static void  reverse(int a[]) {
	int start = 0 , end = a.length -1 ; 
	
	while(start < end) {
		
		int temp = a[start];
		a[start] = a[end];
		a[end] = temp;
		start++;
		end--;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array : ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		System.out.println("Enter the element of Array : ");
		for(int i = 0 ;i < a.length ; i++) {
			a[i] = sc.nextInt();
			
			}
		reverse(a);
		
		for(int i = 0 ;i < a.length ;i++ ) {
			System.out.print(a[i] + " ");
		}
		


	}

}
