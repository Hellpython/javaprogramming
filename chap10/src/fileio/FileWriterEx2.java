package fileio;

import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileWriterEx2 {

	public static void main(String[] args) {
		
		InputStreamReader input = new InputStreamReader(System.in);
		
		try 
		{
			FileWriter writer = new FileWriter("C:/temp/test.txt");
//			int c;
//			while ((c = input.read()) != -1) 
//			{
//				writer.write(c);
//			}
			String name = "홍길동";
			int age = 22;
			
			writer.write(name + " " + age + "\n");  // \n 줄 띄우기
			
			name = "홍길순";
			age = 20;
			
			writer.write(name + " " + age);
			writer.close();
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		
	}

}
