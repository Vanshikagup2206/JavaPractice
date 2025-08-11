// 1. Reverse an Array
// Write a program to reverse the elements of an array 
// in-place without using an additional array.

class ReverseArray{
	public static void main(String args[]){
		int[] arr = {1,2,3,4};
		for(int i = 3; i>=0; i--){
			System.out.print(arr[i] + ","); //4,3,2,1
		}
	}
}