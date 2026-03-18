package continuebreak;

import java.util.Scanner;

public class ContinueEx {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("숫자를 10개 입력해주세요.");
		
		int sum = 0;
		int count = 0;
		for (int i = 0; i < 10; i++) 
		{
			int number = scanner.nextInt();
			if (number <= 0)
			{
				continue;
			}
			
			// ... 아래의 코드가 매우 내용이 많습니다.
			sum += number;
			count++;
			
		}
		System.out.println("합계는 " + sum + " 입니다.");
		System.out.println("평균은 " + (double)sum / count + " 입니다.");
		scanner.close();
	}

}
