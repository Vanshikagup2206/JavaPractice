// 8. Pass Object and Replace Array
// Create a class Data with an array int[] values. 
// Pass this object to a method and replace the entire array with a new one. 
// Is the original array replaced?

import java.util.Arrays;
class Data{
	int[] values;
}
class ReplaceArray{
	public static void replaceArray(Data d){
		d.values = new int[]{10,20,30,40};
	}
	public static void main(String args[]){
		Data d = new Data();
		d.values = new int[]{1,2,3,4};
		replaceArray(d);
		System.out.println(Arrays.toString(d.values));
	}
}