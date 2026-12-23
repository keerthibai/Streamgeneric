package stream.G;
import java.util.stream.*;
public class Streamgen {
	public static void main(String[] args) {
	Stream.generate(()->"java")
	.limit(5)
	.forEach(System.out::println);
	
}
}
