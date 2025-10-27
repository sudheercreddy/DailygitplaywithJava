package Coding;

import java.util.Arrays;

public class ReverseofArrayTempSwap {

	public static void main(String[] args) {

		int a[] = { 2, 3, 4, 66,77,88,5, 6, 7, 8, 9, 10 };
		int i = 0;
		int j = a.length - 1;
		int temp;

		while (i < j) {
			temp = a[i];
			a[i] = a[j];
			a[j] = temp;
			i++;
			j--;

		}
		System.out.println(Arrays.toString(a));

	}
};
