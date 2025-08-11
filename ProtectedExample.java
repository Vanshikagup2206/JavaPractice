import java.util.Scanner;

class Child1 extends Parent{
	boolean isBusy = false;
	protected void getInfo(){
		System.out.println("Child1 Name: " + name + " location : " + location);
	}
	protected void checkBusy(Scanner sc){
		System.out.println("Are you busy? ");
		isBusy = sc.nextBoolean();
	}
	protected void takeParentToHospital(){
		System.out.println("Child1 is taking parents to the hospital");
	}
}
class Friend1 extends Child1{
	boolean friendBusy = false;
	protected void getInfo(){
		System.out.println("Friend Name: " + name + " location : " + location);
	}
	protected void checkBusy(Scanner sc){
		System.out.println("Is friend2 busy? ");
		friendBusy = sc.nextBoolean();
	}
	protected void takeParentToHospital(){
		System.out.println("Friend1 is taking parents to the hospital");
	}
}
public class ProtectedExample{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Child2 child2 = new Child2();
		
		Child1 child1 = new Child1();
		child1.name = "Mohit";
		child1.location = "Himachal";
		child1.getInfo();
		
		Friend1 friend1 = new Friend1();
		friend1.name = "Rohit";
		friend1.location = "Himachal";
		friend1.getInfo();
		
		child1.checkBusy(sc);
		
		if(!child1.isBusy){
			child1.takeParentToHospital();
		}else if(child1.isBusy && friend1.friendBusy){
			child2.takeParentToHospital();
		}else{
			friend1.takeParentToHospital();
		}
	}
}