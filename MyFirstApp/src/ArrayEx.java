//Find the maximum & minimum number in an array of integers.
import java.util.*;
public class ArrayEx {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter the Size of Array : ");
		int size = sc.nextInt();
		int a[] = new int[size];
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
		}
		int min = Integer.MAX_VALUE;
		int max =Integer.MIN_VALUE;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max = a[i];
				
			}
			if(a[i]<min){
				min = a[i] ;
				
			}
		}
		System.out.println(max+" is maximam");
		System.out.println(min + " is minimam");
	}

}
