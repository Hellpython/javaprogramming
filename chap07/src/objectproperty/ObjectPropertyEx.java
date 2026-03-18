package objectproperty;

public class ObjectPropertyEx {

	public static void main(String[] args) {
		
		Point point = new Point(10, 20);
		System.out.println(point);
		System.out.println(point.toString());
		System.out.println(point.getClass().getName());
		
		point.print();
		
		System.out.println("Point는 "  + point + "입니다." );

		
	}

}
