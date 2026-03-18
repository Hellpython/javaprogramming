package argument;

class Circle
{
	int radius;
	
	Circle(int radius)
	{
		this.radius = radius;
	}
}

public class ReferencePassing {
	
	static void increase(Circle m)
	{
		m.radius++;
	}

	public static void main(String[] args) {
		
		Circle pizza = new Circle(10);
		
		System.out.println("before: pizza.radius = " + pizza.radius);
		increase(pizza);
		System.out.println("after: pizza.radius = " + pizza.radius);

	}

}
