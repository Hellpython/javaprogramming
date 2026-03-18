package condition;

public class IfEx {

	public static void main(String[] args) {
		
		
		int n = 11;
		
		if (n % 2 == 0) {
			System.out.println(n + "은 짝수입니다.");
			
		} else {
			System.out.println(n + "은 홀수입니다.");
		}
		
		int score = 90;
		String grade;
		
		if (score >= 90) {
			grade = "A";
		} else if (score >= 80) { // score 80  && score < 90
			grade = "B";
		} else if (score >= 70) { // score 70  && score < 80
			grade = "C";
		} else  {
			grade = "F";
		}
		System.out.println(grade);
	}	  
}
