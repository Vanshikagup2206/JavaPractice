// 9. Count Frequency of Elements
// Count how many times each unique element appears in the array.

class CountFrequency{
	public static void main(String args[]){
		int[] arr = {4, 3, 2, 4, 1, 3, 6};
		int count = 0;
		for(int i = 0; i<arr.length; i++){
			for(int j = i+1; j<arr.length; j++){
				if(arr[i] == arr[j]){
					count++; 
				}
			}
			System.out.println("Element: " + arr[i] + " Frequency: " + count);
		}
	}
}