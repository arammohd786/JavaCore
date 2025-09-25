class std{
	
	
	
	String name;
	int age;
	String fathername;
	int fee;
	String schoolname;
	
	void  input(String n , int a, String f , int b , String s){
		
		name = n;
		age = a;
		fathername = f;
		fee = b;
		schoolname = s;
	}
	
	void m(){
		
		System.out.println("Name of the student : " +  name);
		System.out.println("Age of the student : " + age );
		System.out.println("Father name of student : " + fathername);
		System.out.println("Fee of the student : " + fee);
		System.out.println("School name of the student : " + schoolname);
		
		
	}


	
}
public class stduInfoAbstract {
	public static void main(String args[]) {
	
	std a1 = new std();
	std a2 = new std();
	std a3 = new std();
	std a4 = new std();
	std a5 = new std();
	
	
	a1.input("Aram" , 21 , "Irfan" , 100 ,  "SMIC");
	a2.input("Aram" , 21 , "Irfan" , 100 ,  "SMIC");
	a3.input("Aram" , 21 , "Irfan" , 100 ,  "SMIc");
	a4.input("Aram" , 21 , "Irfan" , 100 ,  "SMIC");
	a5.input("Aram" , 21 , "Irfan" , 100 ,  "SMIC");
	
	a1.m();

	System.out.println("------------------------------");
	
	a2.m();

	System.out.println("------------------------------");
	
	a3.m();

	System.out.println("------------------------------");
	
	a4.m();

	System.out.println("------------------------------");
	
	a5.m();
	
	
	
	
	}
}
