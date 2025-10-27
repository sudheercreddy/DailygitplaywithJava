package Prog2;

public class test1 {

	public static void main(String[] args) {
		
	int arr[] = {0, 1, 9, 8, 4, 0, 0, 2, 7, 0, 6};
	
	int index=0;//place for non zero element 
	
	for (int i = 0; i < arr.length; i++) {
        if (arr[i] != 0) {
            arr[index] = arr[i];
            index++;
        }
    }

    // Fill remaining positions with 0
    while (index < arr.length) {
        arr[index] = 0;
        index++;
    }

    // Print result
    for (int num : arr) {
        System.out.print(num + " ");
    }
}
}