import java.util.Scanner;

public class PiarInArray {
	public static void pair(int a[]) {
		int count = 0;
		for(int i = 0 ;i < a.length ;i++) {
			int curr =a[i];
			for(int j = i+1 ; j < a.length ; j++) {
				System.out.print("(" + curr +","+a[j]+")");
				count ++;
			}
			System.out.println();
		}
		System.out.print("Total numbers of pairs : "+count);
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
		
		pair(a);

	}

}
