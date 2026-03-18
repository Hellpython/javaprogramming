package loop;
import java.util.Scanner;

public class WhileEx2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		int n;
		int sum = 0;
		int count = 0;
	
		while ((n = scanner.nextInt()) > 0); {
			sum += n;
			count++;
		}
		System.out.println(sum);
		System.out.println(count);
		System.out.println((double)sum / count);
		
		
		scanner.close();
	}
	
}
