public class Circle implements Shape {
	  private double a;
	  public int r;
	 java.util.Scanner sc = new java.util.Scanner(System.in);
	  public void inputArea() {
		  System.out.print("Enter the radius of circle : ");
		  r=sc.nextInt();
	  }
	public void findArea() {
		 a=3.14*r*r;
	}
	 public void printArea() {
		 System.out.println("Area of Cricle : " + a);
	 }

}
