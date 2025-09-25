class D{
    static int x ;
    static void m() {
    	x++;
    }
	static void show() {
		System.out.println(x);
	}
}
public class AssingmentQues3 {
	public static void main(String args []) {
		System.out.println(D.x);
		D.m();
		D.m();
		D.show();
	}

}
