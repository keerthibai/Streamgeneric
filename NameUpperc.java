package stream.G;
import java.util.*;
public class NameUpperc {
public static void main(String[]args) {
		List<String>name=Arrays.asList("keerthi","kavi");
		name.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
	}
}

