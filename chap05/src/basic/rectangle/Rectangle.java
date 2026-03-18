package basic.rectangle;

// width, height
// getArea()
public class Rectangle {
	int width;
	int height;
	String name;
	
	// 생성자 추가
	// 폭, 높이를 가지는 생성자
	// 매개변수가 없는 생성자
	
	Rectangle () 
	{
		this.name = "기본";
		this.width = 1;
		this.height = 1;
	}
	
	Rectangle (int width, int height) 
	{
		this.width = width;
		this.height = height;
	}

	Rectangle (String name, int width, int height) 
	{
		this.name = "기본";
		this.width = width;
		this.height = height;
	}

	double getArea()
	{
		return this.width * this.height;
	}
	
}
