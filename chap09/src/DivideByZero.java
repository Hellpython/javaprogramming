import java.util.InputMismatchException;
import java.util.Scanner;

public class DivideByZero {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		try 
		{
				int dividend = scanner.nextInt(); // 나뉨수
				int divisor = scanner.nextInt(); // 나눗수
				
				int result = dividend / divisor;
		
				System.out.println(result);
		}
		catch(ArithmeticException e)
		{
			System.err.println("나눈수는 0이 될 수 없습니다.");
		} 
		catch(InputMismatchException e)
		{
			System.err.println("입력 타입이 맞지 않습니다.");
		}
		
		scanner.close();
				
		
	}
	
	
}
