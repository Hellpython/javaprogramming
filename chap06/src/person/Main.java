package person;

public class Main {

	public static void main(String[] args) {
		// 업캐스팅
		Person person1 = new Person("커리");
		Person person2 = new Student("양희찬", "모바일융합공학과", "20221028", 3);
		Person person3 = new StudentWorker("조던", "모바일융합공학과", "20221028", 3, "한밭대학교", "2학년", 1000000);
		
		person1.printPerson();
		System.out.println("");
		
		// 다운캐스팅 - 강제 형변환
		if (person2 instanceof Student)
		{
			((Student)person2).printStudent();
		}
		else 
		{
			person2.printPerson();
		}
		
		System.out.println("");
		
		if (person3 instanceof Student)
		{
			((StudentWorker)person3).printStudentWorker();		
		}
		else if(person3 instanceof Student)
		{
			((StudentWorker)person2).printStudentWorker();
		}
		else 
		{
			person3.printPerson();
		}
		
		System.out.println("");
		
		if (person1 instanceof Student)
		{
			((Student)person1).printStudent();
		}
		else 
		{
			person1.printPerson();
		}
	}

}
