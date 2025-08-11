// Type Casting::
// Type casting is when assign a value of one primitive data type to another type.

// Two Type of Casting
	// Widening Casting(automatically)
		// converting a smaller to a larger type size
		// byte -> short -> char -> int -> long ->float -> double
		
	// Narrow Casting (Manually) :: 
	// converting  larger to smaller 
	// double > float > long > int > char >short > byte
	
	// public class Demo{
		// public static void main(String args[]){
			// int a = 10;
			// double d = a ;// automatically
			// System.out.println(a);// 10
			// System.out.println(d);// 10.0
		// }
	// }
	// public class Demo2{
		// public static void main(String args[]){
			// double d = 6.542;// 
			// int a = (int)d;// Manually
			// System.out.println(a);// 6
			// System.out.println(d);// 6.542
		// }
	// }
	
	
	// _______________________________________
	
	// package:: import java.util.Scanner
	// package:: import java.lang.Math
	
	// Methods ::
	// Math.abs(int) Absolute Value :: 	Math.abs(-5) ::  5 
	// Math.abs(float)
	// Math.max(10,20) :: 20
	// Math.min(10,20) :: 10
	// Math.pow(2,4) :: 2^4 = 16
	// Math.sqrt(25) :: 5
	// Math.cbrt(27) :: 3
	// Math.round(4.6) :: 5
	// Math.round(4.3) :: 4
	// Math.random() :: 0.0 to 1.0
	
// double randomValue = Math.random();
	// Random 1 to 10;
	// (int)(Math.random()*10)+1;
	
	
	0.565243646 *10 // 0-9
	// (Math.random()*10);// 0.565243646 *10 // 0-9
	// (Math.random()*10);// 0.565243646 *10 // 0-9
	// (Math.random()*10);// 0.565243646 *10 // 0-9
	1 to 10 
	
	// min = 1 max =6
	
// (int)(Math.random()*(max-min+1))+min;
	
	// (0.543 *(6-1+1))+1
	
	// double minDouble = 5.5, maxD = 10.5;
	
	// Random print 1 to 100  odd number
	// ((int)(Math.random() * 50)) * 2 + 1; // odd
	
	// ((int)(Math.random() * 50) + 1) * 2; // even
	
	
	// 0.23 *50 = 11 *2 = 22 +1 =23
	// 0.23 *50 = 11.5 +1 = 12*2 =24
	
	10 to 20 Even number
	// Math.random()*5 // 0 - 5.999
	// (int) 0 to 5
	// (Math.random()*6 )*2// 0 - 5
	0,2,4,6,8,10
	// Add 10
	// 10+(int)(Math.random()*6 )*2
	
	// String color[]={"Red","Green","Blue","Yellow","Orange","white","Black","Pink"}
	
	
// int index = (int)(Math.random()*color.length)

// SOP(color[index]);

// A - Z // 65 - 90
// (char)((int)(Math.random() * 26) + 65);
// (char)((int)(Math.random() * 26) + 'A');

			
import java.lang.Math;
import java.util.Arrays;
class DemoClass{
	public static void main(String args[]){
		int a = 10;
		float b = a;//automatic 10.0
		int c = (int)b;//manually
		String str = "Java Programming";
		System.out.println("a: " + a);
		System.out.println("b: " + b);
		System.out.println("c: " + c);
		System.out.println(Arrays.toString(str.split(" ")));
		//0-9
		System.out.println("random value: " + Math.random());
		System.out.println("random value: " + Math.random());
		System.out.println("random value: " + Math.random());
		//1-10
		System.out.println("random value: " +(int)(Math.random()*10));
		System.out.println("random value: " +(int)(Math.random()*10));
		System.out.println("random value: " +(int)(Math.random()*10+1));
		System.out.println("random value: " +(int)(Math.random()*10+1));
		//1-6
		int max = 6, min = 1;
		System.out.println("Dice values: " +(int)(Math.random()*(max-min+1)+min));
		System.out.println("Dice values: " +(int)(Math.random()*(max-min+1)+min));
		System.out.println("Dice values: " +(int)(Math.random()*(max-min+1)+min));
		System.out.println("Dice values: " +(int)(Math.random()*(max-min+1)+min));
		System.out.println("Dice values: " +(int)(Math.random()*(max-min+1)+min));
		System.out.println("Dice values: " +(int)(Math.random()*(max-min+1)+min));
		//5.5-10.5
		double maxDouble = 10.5f, minDouble = 5.5f;

		System.out.println("Dice values: " +(float)(Math.random()*(maxDouble-minDouble)+min));
		System.out.println("Dice values: " +(float)(Math.random()*(maxDouble-minDouble)+min));
		System.out.println("Dice values: " +(float)(Math.random()*(maxDouble-minDouble)+min));
		
		//1-100 only odd numbers
		// *5 -- 0-4.999
		
		System.out.println("Odd values: " +((int)(Math.random()*50)*2+1));
		System.out.println("Odd values: " +((int)(Math.random()*50)*2+1));
		System.out.println("Odd values: " +((int)(Math.random()*50)*2+1));
		//10-20 even number

		System.out.println("Even values: " +(int)((Math.random()*5)*2+10));
		System.out.println("Even values: " +(int)((Math.random()*5)*2+10));
		System.out.println("Even values: " +(int)((Math.random()*5)*2+10));
		//capcha 65-90
		// System.out.println(color[(int)(Math.random()*color.length)]

		System.out.println("Capcha: " + (char)((int)(Math.random()*26)+65));
		System.out.println("Capcha: " + (char)((int)(Math.random()*26)+65));
		System.out.println("Capcha: " + (char)((int)(Math.random()*26)+65));
		System.out.println("Capcha: " + (char)((int)(Math.random()*26)+65));
		
	}
}