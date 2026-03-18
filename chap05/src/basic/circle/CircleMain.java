package basic.circle;

public class CircleMain {

	public static void main(String[] args) {
		
//		Circle pizza2= new Circle("페퍼로니피자", 20);
//		System.out.println(pizza2.name + "의 면적은 " + pizza2.getArea() + "입니다.");
//		
//		Circle pizza3= new Circle("치즈피자");
//		System.out.println(pizza3.name + "의 면적은 " + pizza3.getArea() + "입니다.");
//		
//		Circle pizza4= new Circle(30);
//		System.out.println(pizza4.name + "의 면적은 " + pizza4.getArea() + "입니다.");



		Circle pizza;
		
//		 Circle 객체(안스턴스, instance) 생성
		pizza = new Circle();
		pizza.radius = 10;
		pizza.name = "자바피자";
		
		double area = pizza.getArea();
		System.out.println(pizza.name + "의 면적은 " + area + "입니다.");
		
		// 자바 도넛 객체, 반지름 = 2
		Circle donut;
		
		donut = new Circle();
		donut.radius = 2;
		donut.name = "자바 도넛";
		
		System.out.println(donut.name + "의 면적은 " + donut.getArea() + "입니다.");
	}

}
