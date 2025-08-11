import java.util.Scanner;

class Parent{
	protected String name,location;
	protected void takeParentToHospital(){
		System.out.println("Either child1 or child2 will take the parents to the hospital");
	}
}
class Child2 extends Parent{
	boolean isBusy = false;
	protected void getInfo(){
		System.out.println("Child2 Name: " + name + " location : " + location);
	}
	protected void checkBusy(Scanner sc){
		System.out.println("Is child2 busy? ");
		isBusy = sc.nextBoolean();
	}
	protected void takeParentToHospital(){
		System.out.println("Child2 is taking parents to the hospital");
	}
}
class Friend2 extends Child2{
	boolean friendBusy = false;
	protected void getInfo(){
		System.out.println("Friend Name: " + name + " location : " + location);
	}
	protected void checkBusy(Scanner sc){
		System.out.println("Is friend2 busy? ");
		friendBusy = sc.nextBoolean();
	}
	protected void takeParentToHospital(){
		System.out.println("Friend2 is taking parents to the hospital");
	}
}
public class ProtectedConcept{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Child1 child1 = new Child1();
		
		Child2 child2 = new Child2();
		child2.name = "Mohan";
		child2.location = "Punjab";
		child2.getInfo();
		
		Friend2 friend2 = new Friend2();
		friend2.name = "Rohan";
		friend2.location = "Punjab";
		friend2.getInfo();
		
		child2.checkBusy(sc);
		friend2.checkBusy(sc);
		if(!child2.isBusy){
			child2.takeParentToHospital();
		}else if(child2.isBusy && friend2.friendBusy){
			child1.takeParentToHospital();
		}else{
			friend2.takeParentToHospital();
		}
	}
}