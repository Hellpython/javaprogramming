package student;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentManager {

	private static final int MAX_STUDENTS = 100;
	private static final String FILE_NAME = "C:/temp/student.txt";
	
	private Student[] students = new Student[MAX_STUDENTS];
	private int studentCount = 0;
	
	public void addStudent(final Student student)
	{
		students[studentCount++] = student;
	}
	
	public void print()
	{
		for (int i = 0; i < studentCount; i++)
		{
			System.out.println((i + 1) + ": " + students[i].getName() + ", " + students[i].getAge());
		}
	}
	
	// 파일에서 읽어서 student 배열에 추가하는 코드 완성
	public void load()
	{
		File file = new File(FILE_NAME);
			try 
			{
				Scanner scanner = new Scanner(file);
				int count = scanner.nextInt();
				for (int i = 0; i < count; i++)
				{
					String name = scanner.next();
					int age = scanner.nextInt();
					students[studentCount++] = new Student(name, age);
				}
				scanner.close();
			}
			catch (FileNotFoundException e) 
			{
				e.printStackTrace();
			}
		
	}
	public void save()
	{
		try {
			FileWriter writer = new FileWriter("C:/temp/student.txt");
			writer.write(studentCount + "\n");
			for (int i = 0; i < studentCount; i++)
			{
				Student student = students[i];
				writer.write(student.getName() + " " + student.getAge());
			}
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
