package loop;

public class WhileEx {

	public static void main(String[] args) {
		
		// 1~10의 합계를 구하시오
		int sum = 0;
		int i = 1;
		while (i <= 10) {
			sum += i;
			i++; // 반복을 결정하는 문장이 있어야 함..
		}
		System.out.println("반복에 사용한 i의 값은 " + i + "입니다.");
		
		System.out.println("합계는 " + sum +"입니다.");
		
		while (true) {
			System.out.println("+");
		}
		
	}

}
