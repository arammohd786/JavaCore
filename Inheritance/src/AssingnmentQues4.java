class K{
	int x=10;
	K(){
		System.out.println("Hi A");
		
	}
	K(int a){
		this();
		System.out.println("Hello A");	
		x=a;
	}
	
}
class L extends K{
	int y;
	L(){
		super(5);
		System.out.println("Hi B");
		
	}
	L(int a){
		x=y=a;
		System.out.println("Hello B");
	}
}
public class AssingnmentQues4 {

	public static void main(String[] args) {
		L a = new L();
		L b = new L(5);
		System.out.println(a.x + "\t" + a.y);
		System.out.println(b.x + "\t" + b.y);

	}

}
