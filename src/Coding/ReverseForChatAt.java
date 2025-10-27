package Coding;

public class ReverseForChatAt {

	public static void main(String[] args) {
		String inputStr = "Sudheer Chittireddy";
		
		String reverseIs = "";

		for (int i = inputStr.length()-1; i >= 0; i--) {
			reverseIs= reverseIs+inputStr.charAt(i);
		}
		System.out.println("Original stringis--"+ inputStr);

		System.out.println("Reverse of the stringis--"+ reverseIs);

	}

}
