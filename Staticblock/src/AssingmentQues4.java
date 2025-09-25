
public class AssingmentQues4  {
	  static int x ;
	    int y ;
	    
	    void m(int a) {
	    	
	    	y=a;
	    }
	public static void main(String args []) {
		System.out.println(AssingmentQues4 .x);
		AssingmentQues4 a = new AssingmentQues4 ();
		a.m(4);
		a.x = 3;

		System.out.println(AssingmentQues4 .x);
		System.out.println(a.y);
		System.out.println(a.x);
		
		
	}

}
