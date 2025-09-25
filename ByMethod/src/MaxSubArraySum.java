import java.util.Scanner;

public class MaxSubArraySum {
	public static void subarraysum(int a[]) {
		int currsum=0 ;
		int maxsum = Integer.MIN_VALUE;
		  for(int i = 0 ; i<a.length ;i++) {
			  int start = i;
			  for(int j = i ; j < a.length ; j++) {
				  int end = j;
				  currsum = 0;
				  for( int k =start ;k <= end ; k++) {
					  currsum+=a[j];
				  }
				  System.out.println(currsum);
				  
				  if(maxsum<currsum) {
					  maxsum = currsum;
				  }


			  }
		
		  }  
		  
		  System.out.print("Maximum sum of Subarray is : " + maxsum);
		  
		  
		 
		 
		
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
		subarraysum(a);
	}

}