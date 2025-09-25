
public class StudentInfo {

	public static void main(String[] args) {

		Student a1 = new Student();
		Student a2 = new Student();
		Student a3 = new Student();
		Student a4 = new Student();
		Student a5 = new Student();
		
		
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a4);
		System.out.println(a5);
		
		System.out.println("-----------------------------");
		
		System.out.println(a1.name + " "+a1.age + " "+a1.fathername + " "+a1.fee + " "+a1.schoolname );
		System.out.println(a2.name + " "+a2.age + " "+a2.fathername + " "+a2.fee + " "+a2.schoolname );
		System.out.println(a3.name + " "+a3.age + " "+a3.fathername + " "+a3.fee + " "+a3.schoolname );
		System.out.println(a4.name + " "+a4.age + " "+a4.fathername + " "+a4.fee + " "+a4.schoolname );
		System.out.println(a5.name + " "+a5.age + " "+a5.fathername + " "+a5.fee + " "+a5.schoolname );
		
		a1.name = "yoyo gupta";
		a1.age = 16;
		a1.fathername = "gupta ji";
		a1.fee = 1000;
		a1.schoolname = "abc";
		
		a2.name = "cheeta khan";
		a2.age = 117;
		a2.fathername = "khan ji";
		a2.fee = 1000;
		a2.schoolname = "xyz";  
		
		a3.name = "bala bala";
		a3.age = 19;
		a3.fathername = "bala ji";
		a3.fee = 1000;
		a3.schoolname = "wxy";
		
		a4.name = "gogo gupta";
		a4.age = 16;
		a4.fathername = "gupta ji";
		a4.fee = 1000;
		a4.schoolname = "pio";
		
		a5.name = "Bhaskar mauyra";
		a5.age = 16;
		a5.fathername = "mauyr2 ji";
		a5.fee = 1000;
		a5.schoolname = "ak memorial";
		
		System.out.println("-----------------------------");
		
		System.out.println(a1.name + " "+a1.age + " "+a1.fathername + " "+a1.fee + " "+a1.schoolname );
		System.out.println(a2.name + " "+a2.age + " "+a2.fathername + " "+a2.fee + " "+a2.schoolname );
		System.out.println(a3.name + " "+a3.age + " "+a3.fathername + " "+a3.fee + " "+a3.schoolname );
		System.out.println(a4.name + " "+a4.age + " "+a4.fathername + " "+a4.fee + " "+a4.schoolname );
		System.out.println(a5.name + " "+a5.age + " "+a5.fathername + " "+a5.fee + " "+a5.schoolname );
		
		System.out.println("-----------------------------");
		
		int total = a1.fee +a2.fee +a3.fee +a4.fee +a5.fee ;
		System.out.println(total);
		
		System.out.println("-----------------------------");
		
		Student b = a1;
		 b.fee = 1500;
		 System.out.println(a1.fee);
		 System.out.println(a1);
		 System.out.println(a1);
		

	}

}
class Student{
	
	String name;
	int age;
	String fathername;
	int fee;
	String schoolname;

	
	
}