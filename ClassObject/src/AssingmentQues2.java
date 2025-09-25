 class BBB{
	 String name;
	 private int age;
	 String colour;
	 void input() {
		 name = "xyz";
		 age = 15;
	 }
	 void show() {
		 System.out.println(name + age + colour);
	 }
 }
public class AssingmentQues2 {

	public static void main(String[] args) {
		
		BBB a = new BBB();
		a.show();
		a.input();
		
		BBB b = new BBB();
		a.show();
		b.show();

		
		
		
		

	}

}
