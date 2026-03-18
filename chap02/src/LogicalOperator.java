
public class LogicalOperator {

	public static void main(String[] args) {
		System.out.println('a' > 'b');
		System.out.println(3 >= 2);
		System.out.println(-1 < 0 );
		System.out.println(3.45 <= 2);
		System.out.println(3 == 2);
		System.out.println(3 != 2);
		System.out.println((3 != 2) && (-1 > 0));
		System.out.println((3 != 2) ^ (-1 > 0));
		System.out.println((3 < 2) || (-1 > 0));
		
		//조건 연산자
		int x = 3, y = 5;
		int result = (x > y) ? (x - y) : (y - x);
		System.out.println(result);
		
	}

}
