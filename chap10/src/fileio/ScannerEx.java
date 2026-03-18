package fileio;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ScannerEx {

	public static void main(String[] args) {
		
		File file = new File("C:/temp/test.txt");
		
//		System.out.println(file.getPath());
//		System.out.println(file.getName());
//		System.out.println(file.exists());
		if (!file.exists())
		{
			System.out.println("파일이 없습니다!");
			return;
		}
		try 
		{
			Scanner scanner = new Scanner(file);
			int count = scanner.nextInt();
			
			for (int i = 0; i < count; i++)  // 반복을 써서 첫재쭐뿐만 아니라 나머지 줄까지 출력
			{
				String name = scanner.next();
				int age = scanner.nextInt();
				System.out.println("이름은 " + name + " 나이는 " + age);
			}
	
			scanner.close();
		} 
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
//		Scanner scanner = new Scanner(new file("C:/temp/test.txt");
	}

}
