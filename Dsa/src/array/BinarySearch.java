package array;
import java.util.*;

class Short{
	public int[] A(int a[]){
	 for(int turn = 0 ; turn < a.length -1 ; turn++) {
		 for(int i=0; i < a.length - 1 - turn; i++ ) {
			 if(a[i] > a[i+1]) {
				 int temp = a[i];
				a[i] = a[i+1];
				a[i+1] = temp; 
			 }
		 }
	 }
	return a;
	}
}
 
public class BinarySearch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the the size of Array : ");
		int n =sc.nextInt();
		System.out.println("Enter the element of Array : ");
		int a[] = new int[n];
		int i;
		for( i=0; i<a.length; i++) {
			a[i] = sc.nextInt();
		}
		System.out.print("Enterd Array : ");
		for( i=0; i<a.length; i++) {
		System.out.print(a[i] + " ");
		}
		System.out.println();
		Short st = new Short();
		int b[]= st.A(a);
		 System.out.print("Sorted Array : ");
			for( i=0; i<a.length; i++) {
				System.out.print(a[i] + " ");
			}
			System.out.println();
		System.out.println("Enter the key to search : ");
		int k = sc.nextInt();
		 Search.KeySearch(b,k);
		
		
	}
}

class Search{
	public static void KeySearch(int a[],int b) {
		int start = 0 , end = a.length-1;
		boolean flag = true;
		int t = 0, j=0;
		while(start <= end ) {
			int mid = (start+end)/2;
			if(a[mid]==b) {
				
				
				if( flag) {
					t = mid;
					flag = false;
				}else {
					j=mid;
				}
				start = mid+1;
			}
			if(a[mid] < b) {
				start = mid + 1;
			}else {
				start = mid - 1;
			}
		}
		
		
			System.out.println(b + " is at index : " + t + " , " + j);
		
 	}
}

 



