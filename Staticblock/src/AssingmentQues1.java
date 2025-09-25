class BA{
	static int x ;
	void m() {
		x++;
		System.out.println(x);
	}
	
	static void setX(int a ) {
		x =a;
	}
}
public class AssingmentQues1 {
	public static void main(String args []) {
		BA a = new BA();
		System.out.println(a.x);
		a.m();
		BA.setX(15);
		a.m();
	}

}
