import java.util.Scanner;

public class SubArrays {
	public static void subarray(int a[]) {
		int sum=0 ;
		int k;
		  for(int i = 0 ; i<a.length ;i++) {
			  int start = i;
			  for(int j = i ; j < a.length ; j++) {
				  int end = j;
				  for( k =start ;k <= end ; k++) {
					  System.out.print(a[k] + " ");
					  sum = sum + a[k];
				  }
				  System.out.println();
			  }
			  System.out.println(sum);
			  System.out.println();
			  sum=0;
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
		subarray(a);
	}

}
