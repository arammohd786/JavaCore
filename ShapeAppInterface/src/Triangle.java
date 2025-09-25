
public class Triangle implements Shape {
	private double a; 
	public int h;
	public int b;
	 java.util.Scanner sc = new java.util.Scanner(System.in);
	  public void inputArea() {
		  System.out.print("Enter the height og triangle : ");
		  h=sc.nextInt();
		  System.out.print("Enter the base of triangle : ");
		  b=sc.nextInt();
	  }

	public void findArea() {
		a = 0.5 *h*b;
	}
	public void printArea() {
		System.out.println("Area of Triangle : " + a);
		
	}

}
