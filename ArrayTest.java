/*array
int[] arr = new int[5];
int[] arr = {1,2,3};
Arrays - java.util
have static methods
toString()
sort()
*/
import java.util.Arrays;
public class ArrayTest{
	public static void main(String args[]){
		int[] arr = {2,4,3,1,6};
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));//1,2,3,4,6
	}
}