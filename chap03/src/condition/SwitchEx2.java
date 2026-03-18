package condition;

public class SwitchEx2 {

	public static void main(String[] args) {
		
		// switch에 문자열(String)을 사용(Java (1.)7~)
		String answer = "예";
		
		switch (answer) {
			case "예":
				System.out.println("긍정응답");
				break;
			case "아니오":
				System.out.println("부정응답");
				break;
			default:
				System.out.println("잘못된 응답입니다.");
		}
		
		
	}
	

}
