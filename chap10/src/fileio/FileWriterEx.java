package fileio;

import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileWriterEx {

	public static void main(String[] args) {
		
		InputStreamReader input = new InputStreamReader(System.in);
		
		try 
		{
			FileWriter writer = new FileWriter("C:/temp/test.txt");
			int c;
			while ((c = input.read()) != -1) 
			{
				writer.write(c);
			}
			writer.close();
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		
	}

}
