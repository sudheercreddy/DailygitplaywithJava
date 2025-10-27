package Prog2;

import java.math.BigInteger;

public class Factorial2BigNumbers {

	public static void main(String[] args) {

		// factorial of 5?
		int n=10;
		BigInteger results = BigInteger.ONE;
		
		
		
		for(int i=1;i<=n;i++) {
			results=results.multiply(BigInteger.valueOf(i));
		}
		System.out.println(results);
	}

}
