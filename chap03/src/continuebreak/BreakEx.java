package continuebreak;

import java.util.Scanner;

public class BreakEx {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		// exit가 입력되면 프로그램 종효
		for (;;) 
		{ // while(true)
			String input = scanner.nextLine();
			System.out.println(input);
			if (input.equals("exit"))
			{
				break;
			}
		}
		
		System.out.println("프로그램을 종료합니다.");
		scanner.close();
	}

}
