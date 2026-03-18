package array;

import java.util.Scanner;

public class ArrayAccess {

	public static void main(String[] args) {
		// 크기 5인 정수 배열 만들고, 입력 받아서 출력하는 프로그램
		
		Scanner scanner = new Scanner(System.in);
		
		// 크기 5인 정수 배열 
		
		int[] intArray = new int[5];
		
		for (int i = 0; i < 5; i++)
		{
			intArray[i] = scanner.nextInt();
		}
		for (int i = 0; i < 5; i++)
		{
			System.out.println(intArray[i]);
		}
		scanner.close();
	}

}
