package basic.circle;

public class Circle {
	
	// 필드, 멤버 변수
	int radius;
	String name;
	
	// 생성자
	// 생성자가 하나라도 선언되어 있으면 
	// 기본 생성자는 만들어지지 않음
	Circle(String name, int radius)
	{
		this.name = name; 
		this.radius = radius;
	}
//	
//	Circle(String name)
//	{ // 오버로딩 (overloading)
//		this.name = n;
//		this.radius = 10;
//	}
//	
//	Circle (int radius)
//	{
//		this.name = "기본";
//		this.radius = r;
//	}
//	
	Circle() 
	{
		this.name = "기본";
		this.radius = 10;
	}
	
	// 기본 생성자 (default constructor)
	// 생성자가 하나도 없으면 자동으로 만들어짐
//	Circle()
//	{
//		
//	}
	
	// 메소드(method), 맴버 함수
	double getArea()
	{
		return 3.14 * this.radius * this.radius;
	}
}
