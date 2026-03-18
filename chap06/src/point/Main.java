package point;

public class Main {

	public static void main(String[] args) {
		
		Point point = new Point(1, 2);
//		point.set(1, 2);
		point.showPoint();
		
		System.out.println("------------------------------");
		
//		ColorPoint colorPoint = new ColorPoint();

		ColorPoint colorPoint = new ColorPoint("orange", 3, 4);
//		colorPoint.set(3, 4);
//		colorPoint.setColor("orange");
		colorPoint.showColorPoint();
		
		System.out.println("------------------------------");
		
// 		업캐스팅(upcasting) - 서브 클래스 객체를 수퍼 클래스 변수에 할당
		Point point2 = new ColorPoint("orange", 3, 4);
		Point point3 = new Point(5, 6);
		
		if (point2 instanceof ColorPoint)
		{
			((ColorPoint)point2).showColorPoint();
		}
		else 
		{
			point2.showPoint();
		}
		
		point3.showPoint();
		
		colorPoint.showColorPoint();
	

	}

}
