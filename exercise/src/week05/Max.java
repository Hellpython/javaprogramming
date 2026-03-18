package week05;

public class Max {
		public static void main(String[] args) {
			   int[] numbers = {18, 5, 30, -4, 15};


			   int max = numbers[0]; // max를 배열의 첫 번째 요소로 초기화
			   	// 코드를 작성하시오.
			   for (int i = 0; i < numbers.length; i++)
			   {
				   numbers[i] = numbers[2];
			   }
			   for (int number : numbers)
			   {
				   System.out.println("배열의 최댓값은" + number + "입니다.");
			   }

	}

}
