import java.util.*;
public class ArrayOne {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the size of Array : ");
	 int size = sc.nextInt();	
	 int a[] = new int[size];
	 for(int i=0;i<size;i++) {
		 a[i]= sc.nextInt();
		 
	 }
	 System.out.print("Entetr the number to find : "); 
	 int x=sc.nextInt();
	 for(int i=0;i<size;i++) {
		 if(a[i]==x) {
			 System.out.println("Find the number at index : "+ i);
			 break;
		 }
	 }
	 
	}

}
