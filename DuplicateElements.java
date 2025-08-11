// 2. Find Duplicate Elements
// Given an integer array, print all duplicate elements.
// Example: int[] arr = {4, 3, 2, 4, 1, 3, 6};

class DuplicateElements{
	public static void main(String args[]){
		int[] arr = {4, 3, 2, 4, 1, 3, 6};
		for(int i = 0; i<arr.length; i++){
			for(int j = i+1; j<arr.length; j++){
				if(arr[i] == arr[j]){
					System.out.println("Duplicate elements: " + arr[i]); // 4,3
				}
			}
		}
	}
}