package stream.G;

public class Typenulle {
public static void main(String[] args) {
	String value="ABC";
	try {
		int number=Integer.parseInt(value);
		System.out.println(number);
	}
	catch(NumberFormatException e) {
		System.out.println("invalide number format");
		System.out.println(e.getMessage());
	}
}
}
