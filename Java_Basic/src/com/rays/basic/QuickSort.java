package com.rays.basic;

public class QuickSort {

	public static void main(String[] args) {

		// Unsorted array
		int[] numbers = { 15, 9, 7, 13, 12, 16, 4, 18, 11 };

		// Complete array ko sort karna
		quickSortRecursion(numbers, 0, numbers.length - 1);

		// Sorted array print karna
		for (int number : numbers) {
			System.out.println(number);
		}
	}

	public static int partition(int[] numbers, int leftIndex, int rightIndex) {

		// Middle element ko Pivot select karna
		int pivotElement = numbers[(leftIndex + rightIndex) / 2];

		while (leftIndex <= rightIndex) {

			// Pivot se chhote elements ko skip karna
			while (numbers[leftIndex] < pivotElement) {
				leftIndex++;
			}

			// Pivot se bade elements ko skip karna
			while (numbers[rightIndex] > pivotElement) {
				rightIndex--;
			}

			// Agar dono pointers cross nahi hue hain
			if (leftIndex <= rightIndex) {

				// Dono elements ko swap karna
				int tempElement = numbers[leftIndex];

				numbers[leftIndex] = numbers[rightIndex];

				numbers[rightIndex] = tempElement;

				leftIndex++;
				rightIndex--;
			}
		}

		// Next partition ka starting index return karna
		return leftIndex;
	}

	public static void quickSortRecursion(int[] numbers, int leftIndex, int rightIndex) {

		// Array ko divide karne wala index
		int partitionIndex = partition(numbers, leftIndex, rightIndex);

		// Left partition ko sort karna
		if (leftIndex < partitionIndex - 1) {
			quickSortRecursion(numbers, leftIndex, partitionIndex - 1);
		}

		// Right partition ko sort karna
		if (partitionIndex < rightIndex) {
			quickSortRecursion(numbers, partitionIndex, rightIndex);
		}
	}

//	1. Pivot Select: Sabse pehle array ke middle element ko Pivot select karna hai.
//
//	2. Left Side: Pivot se chhote elements ko Pivot ke left side shift karna hai.
//
//	3. Right Side: Pivot se bade elements ko Pivot ke right side shift karna hai.
//
//	4. Low Pointer: Left pointer se elements check karne hain aur Pivot se chhote elements ko skip karna hai.
//
//	5. High Pointer: Right pointer se elements check karne hain aur Pivot se bade elements ko skip karna hai.
//
//	6. Swapping: Jab dono pointers par wrong position wale elements milte hain, toh unhe swap karna hai.
//
//	7. Recursion & New Pivot: Array ke two parts banne ke baad dono parts par same process repeat karna hai. Har recursive call mein us part ka middle element naya Pivot select hoga.
//
//	Simple Definition:
//
//	Quick Sort mein hum ek Pivot select karte hain, Pivot se chhote elements ko left side aur bade elements ko right side arrange karte hain. Phir dono parts ko recursively sort karte hain.
}
