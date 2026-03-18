import java.util.Scanner;

public class ExceptionEx {

	static Scanner scanner = new Scanner(System.in);	

	static int add() throws Exception 
	{
	
		try
		{
			int x = scanner.nextInt(); 
			int y = scanner.nextInt(); 
		
			return x + y;
		} 
		catch (Exception e)
		{
			throw new Exception("입력이 잘못됐어요..");
		}
	}
	

	public static void main(String[] args) {
		try 
		{
			add();
		} 
		catch (Exception e) 
		{
			System.err.println(e.getMessage());
		}
		
		
	}
}
