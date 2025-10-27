package Coding;

public class ReverseStringBuilder {

	public static void main(String[] args) {

		String input = "Sudheer";
		StringBuilder str = new StringBuilder(input);
		String Reversed = str.reverse().toString();
		System.out.println("Original String is :" + input);
		System.out.println("Reversed String is :" + Reversed);
		System.out.println("Hello");

	}

}
