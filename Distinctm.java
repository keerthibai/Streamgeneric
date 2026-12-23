package stream.G; 
import java.util.*;
public class Distinctm {
	
	public static void main(String[]args) {
			List<Integer>number=Arrays.asList(10,20,30,40,50);
			number.stream()
			.distinct()
			.forEach(System.out::println);
		}
	}

