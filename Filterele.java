package stream.G;
import java.util.*;
public class Filterele {
	
		public static void main(String[]args) {
			List<Integer>number=Arrays.asList(10,15,20,30,45);
			number.stream()
			.filter(n->n%2==0)
			.forEach(System.out::println);
		}
}
