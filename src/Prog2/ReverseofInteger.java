package Prog2;

public class ReverseofInteger {

	public static void main(String[] args) {
		int number = 123;
		int lastdigit;
		int reverseNum=0;
		
		while(number!=0) {
			lastdigit= number%10;
			reverseNum=reverseNum*10+lastdigit;
			number=number/10;
		}
System.out.println("the reverseof number is: "+reverseNum);
	}

}
