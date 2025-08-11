// 2. Swap Two Object Values
// Create a class Number with a field value. 
// Create two Number objects and 
// write a method to swap their values.
// Can you swap their references too?

class A{
	int a;
	int b;
}
class B{
	int a;
	int b;
}
public class SwapObject{
	public static void swapObject(A obj1, B obj2){
		obj1.a = obj2.a;
		obj1.b = obj2.b;
	}
public static void main(String args[]){
	A obj = new A();
	obj.a = 10;
	obj.b = 20;
	B objB = new B();
	objB.a = 30;
	objB.b = 50;
	System.out.println("Before swapping values:" + "a :" + obj.a + "b: " + obj.b);
	swapObject(obj, objB);
	System.out.println("After swapping values:" + "a :" + obj.a + "b: " + obj.b);
	}
}