
public class VarPrintEx {

	public static void main(String[] args) {
		
		// var 키워드 (java 10~)
		var price = 200; // 타입 추론
	
		int price2;
		price2 = 200;
		
		var name = "kitae";
		
		var pi = 3.14;
		
		System.out.println(price);
		System.out.printf("%5d\n", price);
		
		System.out.printf("%5.2f", pi);
	}

}
