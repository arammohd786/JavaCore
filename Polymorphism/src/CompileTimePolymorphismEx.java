

	class Addition{
		void m1(int x,int y) {
			int r=x+y;
			System.out.println("Addition= "+r);
		}
		void m2(String x,String y) {
			String r=x+y;
			System.out.println("Concatination= "+r);
		}
		void m3(double x,double y) {
			double r=x+y;
			System.out.println("Sum= "+r);
		}
	}
	public class CompileTimePolymorphismEx {
		public static void main(String[] args) {
			Addition a=new Addition();
			a.m3(3.6,8.9);
			a.m1(56,14);
			a.m2("Hello","Hi");
			a.m1(43,8);
		}
	}

