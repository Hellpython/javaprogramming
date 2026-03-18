package calc;

public class GoodCalc extends Calculator {
	
	
	public int add(int a, int b)
	{
		return a + b;
	}
	
	
	
	
	@Override
	public double average(int[] a)
	{
		double sum = 0;
		for (int v : a)
		{
			sum += v;
		}
		return sum / a.length;
	}
}
