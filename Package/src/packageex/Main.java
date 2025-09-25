package packageex;

//import p1.A;
//import p1.B;
import p1.*;
import p2.*;
import p1.A;

public class Main {

	public static void main(String[] args) {
		A a=new A();
		System.out.println(a.x);
		//System.out.println(a.j);//error
		//System.out.println(a.u);//error
		a.m1();
		B b=new B();
		System.out.println(b.y);
		b.m2();
		
		//p1.C c=new p1.C();//error
		
		p2.A aa=new p2.A();
		System.out.println(aa.h);
		aa.m();
		D d=new D();
		System.out.println(d.z);
		d.m3();
	}

}
