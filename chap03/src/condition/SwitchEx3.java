package condition;

import java.util.Scanner;

public class SwitchEx3 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("월을 입력하시오.");
		int month = scanner.nextInt();
		
		// java 14 ~ , case문에 "," 허용
		// 봄 - 3, 4, 5  여름 - 6, 7, 8 가을 - 9, 10, 11 겨울 -12, 1, 2
		
		switch (month) {
			case 3, 4, 5:
				System.out.println("봄 입니다.");
				break;
			case 6:
			case 7:
			case 8:
				System.out.println("여름 입니다.");
				break; 
			case 9: case 10: case 11:
				System.out.println("가을 입니다.");
				break;
			case 12: case 1: case 2:
				System.out.println("겨울 입니다.");
				break;
			default:
				System.out.println("잘못된 입력입니다.");
		}
		scanner.close();
		
	}
	

}
