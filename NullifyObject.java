// 5. Nullify an Object in Method
// Pass an object to a method and set it to null inside the method. 
// Does the reference become null outside the method? Why or why not?

class Nullify{
	String a;
}
public class NullifyObject{
	public static void nullifyObject(Nullify n){
	n = null;
}
public static void main(String args[]){
	Nullify nul = new Nullify();
	nullifyObject(nul);
	System.out.println("Object values:" + "a: " + nul.a);
	}
}