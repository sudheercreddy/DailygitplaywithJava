package Prog2;

public class LengthLastWordinString {

	public static void main(String[] args) {

		String name1 = "   Sudheer     Chittireddy   amc  ";
		// System.out.println(name1);
		int count = 0;
		// name1 = name1.trim();
		char charArray[] = name1.toCharArray();

		for (int i = charArray.length - 1; i > 0; i--) {
			if (charArray[i] != ' ') {
				count++;
			} else {
				if (count > 0) {
					System.out.println(count);
					break;
				}
			}
			// System.out.print(charArray[i]);

		}

	}

}
