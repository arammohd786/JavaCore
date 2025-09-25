class Emp{
	int x;
	Emp(){
		System.out.println("Hi A");
		x=10;
	}
}
class C extends Emp{
	int y;
	C(){
		System.out.println("Hello B");
		x=15;
	}
	void show() {
		System.out.println(x);
		System.out.println(y);
	}
}
public class AssingnmentQues1 {

	public static void main(String[] args) {
		C c = new C();
		c.show();

	}

}
