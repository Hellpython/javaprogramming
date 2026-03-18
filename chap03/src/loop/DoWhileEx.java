package loop;

import java.util.Scanner;

public class DoWhileEx {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		int n;
		int sum = 0;
		int count = 0;
	
//		while ((n = scanner.nextInt()) != 9) {
//			sum += n;
//			count++;
//		}
		// 숫자가 9가 입력되면 종료, 단 9까지 덧셈해주세요.
		do {
			n = scanner.nextInt();
			sum += n;
			count++;
		} while(n != 9);
			
		
		System.out.println(sum);
		System.out.println(count);
		System.out.println((double)sum / count);
		
		
		scanner.close();
		
		
	}

}
