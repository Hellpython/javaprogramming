package basic.rectangle;


public class RectangleMain {

	public static void main(String[] args) {
		
		// 스마트폰 객체
		// 면적 구하기
		
		Rectangle phone1= new Rectangle();

		System.out.println(phone1.name + "의 면적은 " + phone1.getArea() + "입니디.");
		
		Rectangle phone2= new Rectangle();

		System.out.println(phone2.name + "의 면적은 " + phone2.getArea() + "입니디.");

		Rectangle phone3= new Rectangle();

		System.out.println(phone3.name + "의 면적은 " + phone3.getArea() + "입니디.");

		
//		Rectangle phone = new Rectangle();
//		phone.name = "스마트폰";
//		phone.width = 10;
//		phone.height = 16;
//		
//		System.out.println(phone.name + "의 면적은 " + phone.getArea() + "입니디.");
		
	}

}
