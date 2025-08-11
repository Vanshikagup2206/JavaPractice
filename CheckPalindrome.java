// 5. Check if Array is Palindrome
// Determine whether an integer array is a palindrome (same forward and backward).

class CheckPalindrome{
	public static void main(String args[]){
		int[] arr = {1,2,3,2,1};
		boolean isPalindrome = false;
		for(int i = 0; i< arr.length/2; i++){
			if(arr[i] == arr[arr.length-i-1]){
				isPalindrome = true;
			}else{
				isPalindrome = false;
			}
		}
		if(isPalindrome){
			System.out.println("It is a palindrome");
		}else{
			System.out.println("It is not a palindrome");
		}
	}
}