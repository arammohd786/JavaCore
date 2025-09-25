 class BB{
	 int x = 10;
	 String y ="Rahul";
	 void show() {
		 System.out.println(x+y);
	 }
 }
public class AssingmentQues1 {

	public static void main(String[] args) {
		
		BB a = new BB();
		BB b = new BB();
		a.x =15;
		a.show();
		a.y = "yoyo";
		b.show();
		b.y = "Ram";
		a.show();
		b.show();
		
		

	}

}
