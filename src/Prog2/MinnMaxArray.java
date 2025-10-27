package Prog2;

public class MinnMaxArray {

	public static void main(String[] args) {
		 int[] arr = {12, 5, 9, 21, 3, 17};
		 
		 int min = arr[0];
		 int max = arr[0];

		 
		 for(int i =0 ; i <=arr.length-1;i++) {
			 if(arr[i]<min) {
				 min=arr[i];
			 }
			 if(arr[i]>max) {
				 max=arr[i];
			 }
		 }
		 System.out.println("Min value is: " + min);
		 System.out.println("Min value is: " + max);

	}

}
