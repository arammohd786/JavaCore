class Demo{
	 static int  x ;
	 int y ;
	Demo(){
		
		System.out.println("Hello");
		x=20;
		y=10;
	}
	static {
		System.out.println("Hi");
	}
	
}
public class AssingmentQues2 {

	public static void main(String[] args) {
		Demo a = new Demo();
		Demo b = new Demo();
		System.out.println(a.x);
		System.out.println(a.y);
		System.out.println(b.x);
		System.out.println(b.y);

	}

}
