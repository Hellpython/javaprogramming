package argument;

public class CallByValue {
	
	static void increase(int m)
	{
		m++;
	}

	public static void main(String[] args) {
		
		int n = 10;
		
		System.out.println("before: n = " + n);
		increase(n);
		System.out.println("after: n = " + n);

		
		
		
		
	}

}
