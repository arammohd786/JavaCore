class D{
	int x;
	D(){
		this(2);
		System.out.println("Hi A");
	}
	D(int a){
		x=a;
		System.out.println("Hello A");
	}
}
class E extends D{
	E(){
		System.out.println("Hi B");
		
	}
}
public class AssingnmentQues2 {

	public static void main(String[] args) {
		E b = new E();
		System.out.println(b.x);
	}
		

}
