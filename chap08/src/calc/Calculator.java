package calc;

// 추상클래스 - 객체를 생성할 수 없음
public abstract class Calculator {

	// 추상 메소드 (추상 메소드는 항상 추상클래스에서만)
	public abstract int add(int a, int b);
	
	// 일반 메소드
	public int subtract(int a, int b)
	{
		return a - b;
	}
	
	public abstract double average(int[] a);
	
}
