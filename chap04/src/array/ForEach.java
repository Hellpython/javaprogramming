package array;

public class ForEach {

	public static void main(String[] args) {
		
		int[] numbers = { 1, 2, 3, 4, 5};
		
		// 합계
		
		int sum = 0;
		
		for (int i = 0; i <5; i++)
		{
			sum += numbers[i];
		}
		System.out.println(sum);
		
		sum = 0;
		
		for (int i = 0; i < numbers.length; i++)
		{
			sum += numbers[i];
		}
		System.out.println(sum);
		
		// for-each
		
		for (int number : numbers)
		{
			System.out.println(number);
		}
		
		sum = 0;
		
		for (int number : numbers)
		{
			sum += number;
		}
		System.out.println(sum);
		
		
	}
	

}
