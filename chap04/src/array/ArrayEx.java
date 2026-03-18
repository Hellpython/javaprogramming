package array;

public class ArrayEx {

	public static void main(String[] args) {
		
		// 배열 선언 방법 1
		
		int intArray[]; // 정수배열에 대한 참조 변수

		intArray = new int[5];
		
		intArray[0] = 10;
		intArray[2] = 5;
		
		// 배열 선업 방법 2
		
//		int[] intArray2;
		
		int[] intArray2 = new int[5];
		intArray2[1] = 15;
		
		// 배열 초기화
		
		int[] intArray3 = {1, 2, 3, 4, 5};
		System.out.println(intArray3[4]);
		
//		System.out.println(intArray3[5]);
//		System.out.println(intArray3[-1]);

		double[] doubleArray = {0.1, 0.02, 0.3, 0.04};
		System.out.println(doubleArray[3]);
		
		int[] intArray4 = intArray3;
		System.out.println(intArray4[3]);
		
		
		intArray4[1] = 10;
		System.out.println(intArray4[1]);
		
//		String str;

	}

}
