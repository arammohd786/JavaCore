import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a = sc.nextInt();
		boolean flag = true;
		if( a==0 || a==1) {
			flag = false;
		}
		for(int i = 2; i<=a/2;i++) {
			if(a%i== 0 ) {
				flag = false;
				break;
			}
		}
		
		if(flag == true) {
			System.out.println(a + " is prime number.");
		}else
		{
			System.out.println(a + " is non prime number.");
		}
		
		

		
				
	
	}

}
