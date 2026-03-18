package calc;

class Calculator {
	
	public static int abs(int a)
	{
		return a > 0 ? a : -a;
	}
	public static int max(int a, int b)
	{
		return (a > b) ? a : b;
	}
	public static int min(int a, int b)
	{
		return (a < b) ? a : b;
	}
}
public class  GoodCalc {
	
	public static void main(String[] args) {
		
		System.out.println(Calculator.abs(-5));
		System.out.println(Calculator.max(10, -4));
		System.out.println(Calculator.min(6, -5));

		
	
	}
}

