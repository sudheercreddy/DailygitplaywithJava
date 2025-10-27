package Prog2;

public class MissingNumberArray {

	public static void main(String[] args) {
		int sum = 0;
		for (int i = 0; i <= 6; i++) {
			sum = sum + i;

		}
		System.out.println(sum);

		int arrayNums[] = { 1, 2,3, 4, 5, 6 };
		int arraySum = 0;

		for (int j = 0; j <= arrayNums.length-1; j++) {
			arraySum=arrayNums[j]+arraySum;
		}
			System.out.println(arraySum);
			
			System.out.println("Missing number from Array is :"+ (sum-arraySum));
			
			int sumT=0;
			for(int sumaa :arrayNums) {
				sumT=sumT+sumaa;
			}
			System.out.println(sumT);
	}

}
