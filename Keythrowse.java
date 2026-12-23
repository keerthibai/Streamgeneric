package stream.G;
import java.io.*;
public class Keythrowse {
static void readFile() throws IOException{
	FileReader file=new FileReader("Student.txt");
	file.close();
}
public static void main(String[]args) {
	try {
		readFile();
	}
	catch(IOException e) {
		System.out.println("file error");
	}
}
}
