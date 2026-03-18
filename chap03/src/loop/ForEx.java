package loop;

// 변수는 지역변수, 전역 변수

public class ForEx {

	public static void main(String[] args) {
		
		int sum = 0;
		int i;
		
		for (i = 1; i <= 10; i++) {
			sum += i;
		}
		
		System.out.println("반복에 사용한 i의 값은 " + i + "입니다.");
		
		System.out.println("합계는 " + sum +"입니다.");
		
		for (;;) {
			System.out.println("+");
		}
	}

}
