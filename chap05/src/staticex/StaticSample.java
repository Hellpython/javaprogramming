package staticex;

public class StaticSample {

	public int n;
	public static int m;
	
	public void g()
	{
		System.out.println("call g()");
		this.n = this.n * 10;
	}
	
	// static 메서드는 static 필드만 접근 가능
	// static 메서드는 static 메서드만 호출 가능
	
	public static void f()
	{
		System.out.println("call f()");
	//		this.n = this.n * 10;
			m = m * 2;
//			g();
	}
	public void print()
	{
		System.out.println("n = " + this.n + ", m = " + this.m);
	}
}
