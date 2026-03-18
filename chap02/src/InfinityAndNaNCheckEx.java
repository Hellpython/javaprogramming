import java.util.Scanner;

public class InfinityAndNaNCheckEx {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int x = 5;
		double y = scanner.nextDouble();		
		double z = x / y;
		
		System.out.println(Double.isInfinite(z));
		System.out.println(Double.isNaN(z));
		
		double a = z+2;
		System.out.println(a);
		
		if (Double.isInfinite(z) || Double.isNaN(z)) {
			System.out.println("값 산출 불가");
		}	
		else {
			System.out.println(z + 2);
		}
		
		scanner.close();
	}

}
