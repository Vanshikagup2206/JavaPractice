// 8. Find the Missing Number
// Given an array of n-1 integers from 1 to n, find the missing number.
// Example: int[] arr = {1, 2, 4, 5, 6}; (missing: 3)

class MissingNumber{
	public static void main(String args[]){
		int[] arr = {1,2,4,5,6};
		int sum = 0, num, n = arr.length+1;
		for(int i = 0; i<arr.length; i++){
			sum += arr[i];
		}
		num = (n*(n+1)/2) - sum;
		System.out.println("Missing Number: " + num);//3
	}
}