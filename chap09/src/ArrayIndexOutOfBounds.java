import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayIndexOutOfBounds {

	public static void main(String[] args) {
	
	Scanner scanner = new Scanner(System.in);	
		
	try 
	{	
		int[] intArray = new int[5];
		
		intArray[3] = scanner.nextInt();
		intArray[6] = scanner.nextInt();
	} 
	catch (ArrayIndexOutOfBoundsException e)
	{
		System.err.println("배열 범위를 벗어났습니다!");
	} 
	catch(InputMismatchException e)
	{
		System.err.println("입력 타입이 맞지 않습니다.");
	}
	catch (Exception e)
	{
		System.err.println("실행에 뭔가 문제가 없습니다.");
	}
	finally
	{
		System.err.println("프로그램이 실행됐습니다.");
	}
		
	scanner.close();
	}
}
