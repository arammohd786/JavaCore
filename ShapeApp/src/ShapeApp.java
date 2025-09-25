
public class ShapeApp {

	public static void main(String[] args) {
		
		Shape s;
		s = new Circle();
		s.inputArea();
		s.findArea();
		s.printArea();
		s = new Triangle();
		s.inputArea();
		s.findArea();
		s.printArea();
		s = new Rectangle();
		s.inputArea();
		s.findArea();
		s.printArea();
		
		//or
		
		System.out.println("------------------------");
		
	    Shape s1 = new Circle();
	    Shape s2 = new Triangle();
	    Shape s3 = new Rectangle();
	    s1.inputArea();
	    s1.findArea();
	    s1.printArea();
	    s2.inputArea();
	    s2.findArea();
	    s2.printArea();
	    s3.inputArea();
	    s3.findArea();
	    s3.printArea();
		
	    
	}

}
