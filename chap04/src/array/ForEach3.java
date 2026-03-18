package array;

import java.util.Scanner;

public class ForEach3 {

	public static void main(String[] args) {
		
		
//		String[] fruits = { "포도", "딸기", "샤인머스켓", "토마토", "참외", "복숭아" };
//		
//		for (String fruit : fruits )
//		{
//			System.out.println(fruit);
//		}
		
//		String fruits;  // fruits 참조 변수 만듬
//		new String[6]; // 6개짜리 별도의 공간 만듬
		
		// length 만큼의 과일을 읽어서 배열에 넣고 출력하시오
		
		Scanner scanner = new Scanner(System.in);
		
		
		String[] fruits = new String[6];  // 문자열(참조 변수) 배열 
		
		for (int i= 0; i < fruits.length; i++)
		{
			fruits[i] = scanner.next(); // == fruits[i] = "포도"
		}
		
		for (String fruit : fruits)
		{
			System.out.println(fruit);
		}
		scanner.close();
	}

}
