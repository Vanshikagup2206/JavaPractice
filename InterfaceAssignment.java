// 1. True
// 2. No
// 3. static
// 4. Hello
// 5. True
// 6. constructors
// 7. It will overhide
// 8. 

// interface Calculator{
	// default void add(int a, int b){
		// System.out.println("Sum : " + (a+b));
	// }
	// abstract void multiply(int a, int b);
	// static void info(){
		// System.out.println("This is an interface");
	// }
// }
// public class InterfaceAssignment implements Calculator{
	// public void multiply(int a, int b){
		// System.out.println("Product : " + (a*b));
	// }
	// public static void main(String args[]){
		// InterfaceAssignment obj = new InterfaceAssignment();
		// obj.add(2,3);
		// obj.multiply(2,3);
		// Calculator.info();
	// }
// }

// 9. False
// 10. Because we don't need to make an object of a static method
// 11. Yes
// 12. Hello from A
// 13. Yes
// 14. 

// abstract class Device{
	// void powerOn(){
		// System.out.println("Power is on");
	// }
// }
// class Laptop extends Device{}
// public class InterfaceAssignment{
	// public static void main(String args[]){
		// Laptop laptop = new Laptop();
		// laptop.powerOn();
	// }
// }

// 15. It will call the defaultMethod of interfaceName
// 16. 

interface Logger{
	default void error(){
		System.out.println("Error!");
	}
	default void info(){
		System.out.println("Info");
	}
	static void start(){
		System.out.println("Logger started");
		logIn();
	}
	private void logIn(){
		System.out.prinltn("Login successfull");
	}
}
public class InterfaceAssignment implements Logger{
	public static void main(String args[]){
		InterfaceAssignment obj = new InterfaceAssignment();
		Logger.start();
		obj.info();
		obj.error();
	}
}

// 17. Yes, implementing class must have to override the default method to solve the conflict
// 18. The code will run smoothly without any conflict
// Multiple inheritance
// 19. True
// 20. public and abstract
// abstract and  default