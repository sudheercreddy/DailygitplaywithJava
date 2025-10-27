package testPack;

import java.util.Iterator;

public class testcc {
	String  name = "Myra Nirvana Chittireddy";
	String reversed = "";

	public  void reversed(String nameIs) {

		for (int i = nameIs.length() - 1; i >= 0; i--) {
			reversed = reversed + nameIs.charAt(i);
		}
		System.out.println(reversed);

	}

	public static void main(String[] args) {
		testcc tc1 = new testcc();
		tc1.reversed("Sudheer Kumatr Reddy Chittireddy");

	}

}
