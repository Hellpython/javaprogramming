package array;

public class ForEach2 {

	public static void main(String[] args) {
		
		int[] numbers = { 1, 2, 3, 4, 5};
		
		for (int number : numbers)
		{
			System.out.println(number);
		}
		
		// for-each는 배열을 바꿀 수 없다.
		
//		for (int number : numbers)
//		{
//			number = number * 10;
//			System.out.println(number);
		
		for (int i = 0; i < numbers.length; i++)
		{
			numbers[i] = numbers[i] * 10;
//			System.out.println(number);

		}
		for (int number : numbers)
		{
			System.out.println(number);
		}

		
		
	}

}
