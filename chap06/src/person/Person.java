package person;

public class Person {
	
	private final String name;
	
	public Person(String name)
	{
		this.name = name;
	}
	
	public void printPerson()
	{
		System.out.println("이름: " + name);
	}
}
