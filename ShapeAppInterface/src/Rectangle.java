
public class Rectangle implements Shape {
	private int a;
	 public int l;
	 public int b;
	 java.util.Scanner sc = new java.util.Scanner(System.in);
	  public void inputArea() {
		  System.out.print("Enter the length of rectangle : ");
		  l = sc.nextInt();
		  System.out.print("Enter the birth of rectangle : ");
		  b = sc.nextInt();
	  }

	public void findArea() {
		a = l*b;
	}
	public void printArea() {
		System.out.println("Area of Rectangle : " + a);
	}

}
