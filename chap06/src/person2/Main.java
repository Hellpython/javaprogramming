package person2;

public class Main {

	public static void main(String[] args) {
		// 업캐스팅
		Person person1 = new Person("커리");
		Person person2 = new Student("양희찬", "모바일융합공학과", "20221028", 3);
		Person person3 = new StudentWorker("조던", "모바일융합공학과", "20221028", 3, "한밭대학교", "2학년", 1000000);
		
		// 동적바인딩
		person1.print();
		System.out.println("");
		
		person2.print();
		System.out.println("");
		
		person3.print();
		System.out.println("");
		
		System.out.println(person1.toString());
		System.out.println(person2.toString());
		System.out.println(person3.toString());

		// 다운캐스팅 - 강제 형변환
		if (person2 instanceof Student)
		{
			((Student)person2).print();
		}
		else 
		{
			person2.print();
		}
		
		System.out.println("");
		
		if (person3 instanceof StudentWorker)
		{
			((StudentWorker)person3).print();		
		}
		else if(person2 instanceof Student)
		{
			((Student)person2).print();
		}
		else 
		{
			person3.print();
		}
		
		System.out.println("");
		
		if (person1 instanceof Student)
		{
			((Student)person1).print();
		}
		else 
		{
			person1.print();
		}
	}

}
