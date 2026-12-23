package stream.G;
import java.io.*;
public class Exceptioncheckf {
	public static void main(String[]args) {
		try {
			FileReader file=new FileReader("student.txt");
			
			System.out.println("file open by kavi");
			file.close();
			
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
