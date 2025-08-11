// 3. Find Second Largest Element
// Write a program to find the second largest element in an array.

class SecondLargestElement{
	public static void main(String args[]){
		int[] arr = {10,30,5,40,20};
		for(int i = 0; i< arr.length; i++){
			for(int j = i+1; j< arr.length; j++){
				if(arr[i]<arr[j]){
					int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
				}
			}
		}
		System.out.println("Second largest element: " + arr[1]); //30
	}
}