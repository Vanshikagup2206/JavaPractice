// 10. Find Pair With Given Sum
// Find all pairs of elements in the array whose sum equals a given number.
// Example: arr = {1, 5, 7, -1, 5}, sum = 6 → Output: (1, 5), (7, -1), (1, 5)

class PairWithGivenSum{
	public static void main(String args[]){
		int[] arr = {1,5,7,-1,5};
		int sum = 6;
		for(int i = 0; i<arr.length; i++){
			for(int j = i+1; j<arr.length; j++){
				if(arr[i]+ arr[j] == sum){
					System.out.println("Pairs: (" + arr[i] +"," + arr[j] + ")"); //1,5 1,5 7,-1
				}
			}
		}
	}
}