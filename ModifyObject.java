// 1. Modify Object Property
// Create a class Car with a field color. 
// Write a method that changes the car's color to "Red" and
// test if the change reflects outside the method.

class Car{
	String color;
}
public class ModifyObject{
	public static void modifyObject(Car c){
		c.color = "Red";
	}
	public static void main(String args[]){
		Car c1 =  new Car();
		c1.color = "Blue";
		modifyObject(c1);
		System.out.println("Color:" + c1.color);
	}
}