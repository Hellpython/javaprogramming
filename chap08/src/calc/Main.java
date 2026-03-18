package calc;

public class Main {

	public static void main(String[] args) {
		
		Calculator calculator = new GoodCalc();
		
		System.out.println(calculator.add(10, 20));
		
		System.out.println(calculator.subtract(20, 10));
	}

}
