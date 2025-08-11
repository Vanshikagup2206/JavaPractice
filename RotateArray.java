// 6. Rotate Array by K Steps
// Rotate an array to the right by k positions.
// Example:
// Input: [1, 2, 3, 4, 5], k = 2
// Output: [4, 5, 1, 2, 3]

import java.util.Arrays;
class RotateArray{
	public static void main(String args[]){
		int arr[] = {1,2,3,4,5};
		int arr2[] = new int[arr.length];
		int k = 3, n = arr.length;
		for(int i = 0; i<arr.length; i++){
			arr2[(i+k)%n] = arr[i];
		}
		System.out.println("After rotation: " + Arrays.toString(arr2));// [3,4,5,1,2]
	}
}