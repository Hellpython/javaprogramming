package staticex;

public class StaticEx {

	public static void main(String[] args) {
		
		StaticSample.m = 10;
		StaticSample.f();
		
		StaticSample s1 = new StaticSample();
		
		s1.n = 5;
//		s1.m = 50;
		s1.print();
		s1.g();
		s1.f();
		
		StaticSample s2 = new StaticSample();
		
		s2.n = 8;
		s2.m = 80;
		s2.print();
		s1.print();
		
		StaticSample s3 = new StaticSample();
		
		s3.n = 10;
		s3.m = 100;
		s3.print();
		s2.print();
		s1.print();

		
				
		
	}

}
