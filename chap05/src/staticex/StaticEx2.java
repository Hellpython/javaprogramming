package staticex;

public class StaticEx2 {
	
	static void staticMethod()
	{
		System.out.println("call staticMethod()");
	}
	void nonStaticMethod()
	{
		System.out.println("call nonStaticMethod()");
	}

	public static void main(String[] args) {
		
		StaticEx2.staticMethod();
		staticMethod();

		
		StaticEx2 s = new StaticEx2();
		s.nonStaticMethod();            
		s.staticMethod();
		
		
		
	}

}
