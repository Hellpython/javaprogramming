package fileio;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderEx {

	public static void main(String[] args) {
		
		try 
		{
			FileReader reader = new FileReader("C:/temp/test.txt");
			int c;
			while ((c = reader.read()) != -1) 
			{
				System.out.print((char)c);
			}
			reader.close();
		} 
		catch (FileNotFoundException e) 
		{
			System.err.println("파일를 읽을 수 없거나 or 파일이 없습니다!");
		}
		catch (IOException e)
		{
			
		}
		
		
	}

}
