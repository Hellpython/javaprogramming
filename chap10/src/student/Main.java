package student;

public class Main {

	public static void main(String[] args) {
		
		StudentManager manager = new StudentManager();
		
//		manager.load();
		manager.print();
		
		manager.addStudent(new Student("아무개", 20));
		manager.addStudent(new Student("김길형", 30));
		manager.addStudent(new Student("김길동", 40));

		manager.print();
		manager.save();
		
	}

}
