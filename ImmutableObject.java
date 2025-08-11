// 9. Using Immutable Object
// Pass a String object to a method and try to modify it. 
// What happens and why? (Bonus: Show how wrapper class behavior differs.

public class ImmutableObject{
	static void updateString(String s){
		s = s + "class";
		System.out.println("s:" + s);//helloclass
	}
	public static void main(String args[]){
		String str = "hello";
		updateString(str);
		System.out.println("After update method:" + str);//hello
	}
}