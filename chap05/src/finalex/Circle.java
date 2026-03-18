package finalex;

public class Circle {
	
	private static final double PI = 3.141592653;
	
	private final int radius;
	
	public Circle(int radius)
	{
		this.radius = radius;
	}
	
	public void anyMethod()
	{
//		this.radius = 0;
		// ... 더 많은 내용이 있음 ...
	}
	public double getArea()
	{
		return PI * this.radius * this.radius;
	}
}
