package Prog2;

import java.util.Arrays;

public class PrintevenWordsofString {

	public static void main(String[] args) {
		String input = "Sky is blue and vast";
		String[] arrsyWords = input.split(" ");

		for (int i = 0; i < arrsyWords.length; i++) {
			if (arrsyWords[i].length() % 2 == 0) {
				System.out.println("Word is even - " + arrsyWords[i]);
			}

		}

		for (String i : arrsyWords) {
			if (i.length() % 2 == 0) {
				System.out.println("Word is even - " + i);
			}
		}
	}

}
