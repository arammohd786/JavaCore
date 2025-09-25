class F{
	int x=10;
	F(){
		System.out.println("Hi A");
	}
	F(int a){
		this();
		System.out.println("Hello A");
		x=a;
	}
}
class I extends F{
	I(int b){
		x=b;
		System.out.println("Hi B");
		
	}
}
	
public class AssingnmentQues3 {

	public static void main(String[] args) {
		I c = new I(5);
		System.out.println(c.x);
		F a = new F(3);
		System.out.println(a.x);
		
		
	}

}
