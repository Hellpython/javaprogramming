
public class Type {

	public static void main(String[] args) {
		String toolName = "JDK";
		System.out.println(toolName + 21.0);
		System.out.println(toolName + (2 + 1));
		
		// 자동 타입 변환(promotion)
		
		long m = 25;
		double d = 3.14 * 10;
		System.out.println(m);
		System.out.println(d);
		
		//강제 타입 변환(casting)
		byte n = (byte)1000;
		System.out.println(n);
		
		double d2 = 1.9;
		int n2 = (int)d2;
		System.out.println(n2);
	}

}
