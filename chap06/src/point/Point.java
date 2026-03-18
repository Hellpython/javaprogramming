package point;

public class Point {
	
	private int x;
	private int y;
	
	public Point()
	{
//		super(); 디폴트는 생략
		System.out.println("Point() 실행");
	}
	
	public Point(int x, int y)
	{
		super();
		
		System.out.println("Point(int x, int y) 실행");
		this.x = x;
		this.y = y;
	}
	
	public void set(int x, int y)
	{
		this.x = x;
		this.y = y;
	}
	protected void showPoint()
	{
		System.out.println("(" + x + ", " + y + ")");
	}
}
