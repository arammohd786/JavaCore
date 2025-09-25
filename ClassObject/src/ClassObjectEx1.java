class Stud{
	//system.out.println("Hello student"); //error
	
	void m() {
		System.out.println("Hello Student");
	}
	
	String name;//Data Member or variable or Fields or State.
	String fname;//Data member.
	int age;//Data member.
	int fee = 1000;//Data member.
	String sname ;//Data member.
	//sname = "SMIC";//error
	 void changename(){
		sname="SMIC";
	}
	
	void show(){ //Member Function or Method or behaviour.
		System.out.println(name + " " + age + " " + fname + " " + fee + " " + sname);
		
	}
	
	void input(String n , String m , int o) {
		
		name = n;
		fname = m;
		age = o;
		
	}
	
}
public class ClassObjectEx1 {

	public static void main(String[] args) {
		
		Stud a = new Stud();
		
		a.input("Aram","Irfan",21);
		a.changename();
		a.show();



	}

}
