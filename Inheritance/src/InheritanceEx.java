class A {
	int x=10;
	static int k=10;
	private int h=12;
	public void showH() {
		System.out.println(h);
	}
	void m1() {
		System.out.println("Hello A");
	}
}
class B extends A{
	int y=20;
	void m2() {
		System.out.println("Hello B");
		System.out.println(x);
		System.out.println(k);
		//System.out.println(h);//error
		showH();
		System.out.println(y);
	}
}
public class InheritanceEx {
	public static void main(String[] args) {
		A a=new A();
		a.x=15;
		a.k=15;
		System.out.println(a.x);
		a.m1();
		B b=new B();
		System.out.println(b.x);
		System.out.println(b.k);
		//System.out.println(b.h);//error
		b.showH();
		System.out.println(b.y);
		b.m1();
		b.m2();
	}
}