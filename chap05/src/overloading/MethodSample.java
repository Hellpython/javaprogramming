package overloading;

public class MethodSample {
	
	public int getSum(int i, int j)
	{
		return i + j;
	}
	
	// 매개변수의 개수와 타입이 동일한 경우, 오버로딩 실패
	
//	public double getSum(int i, int j)
//	{
//		return i + j;
//	}

	public int getSum(int i, int j, int k)
	{
		return i + j + k;
	}
	
	public double getSum(double i, double j)
	{
		return i + j;
	}



	public static void main(String[] args) {
		MethodSample a = new MethodSample();
		
		int result1 = a.getSum(1, 2);
		System.out.println(result1);
		
		int result2 = a.getSum(1, 2, 3);
		System.out.println(result2);
		
		double result3 = a.getSum(1.1, 2.2);
		System.out.println(result3);
		
	}

}
