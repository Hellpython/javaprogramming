package array;

import java.util.Scanner;

public class ArrayLength {

	public static void main(String[] args) {

		// 크기 5인 정수 배열 만들고, 입력 받아서 출력하는 프로그램

		Scanner scanner = new Scanner(System.in);

		// 크기 5인 정수 배열

		int[] intArray = new int[4];

		for (int i = 0; i < intArray.length; i++) 
		{
			intArray[i] = scanner.nextInt();
		}
		for (int i = 0; i < intArray.length; i++) 
		{
			System.out.println(intArray[i]);
		}
		// 배열의 모든 값을 더하여 sum 변수에 저장하여 출력한다.
		int sum = 0;

		for (int i = 0; i < intArray.length; i++)
		{
			sum += intArray[i];
		}
		System.out.println("합계는 " + sum + "입니다.");
		System.out.println("평균은 " + (double)sum / intArray.length+ " 입니다.");
		scanner.close();

	}

}
