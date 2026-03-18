package point;

public class ColorPoint extends Point {
	
	private String color;
	
//	public ColorPoint()
//	{
//		super(); 디폴트는 생략
//		System.out.println("ColorPoint() 실행"); 원래 출력 안 함 학습중이라 예외
//	}
	
	public ColorPoint(String color, int x, int y)
	{	
		super(x, y);
		System.out.println("ColorPoint(String color, int x, int y) 실행");
		this.color = color;
		
//		this.x = x;
//		this.y = y;
	}
	
//	public ColorPoint(String color)
//	{
//		this.color = color;
//		System.out.println("ColorPoint(String color) 실행");
//	}
	
	public void setColor(String color)
	{
		this.color = color;
	}
	
	
	public void showColorPoint()
	{
		System.out.print(color);
		this.showPoint();
//		System.out.println("(" + color + ":" + x + "," + y + ")");
		
	}
}
