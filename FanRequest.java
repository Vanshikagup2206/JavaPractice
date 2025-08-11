import java.util.Scanner;

class Fan {
	String brand; 
	Double price;
	boolean isOn;
	Fan(String brand,Double price){
		this.brand = brand;
		this.price = price;
	}
	public void on(){
		System.out.println(this + " Brand: " + brand + " on");
		isOn = true;
	}
	public void off(){
		System.out.println(this + " Brand: " + brand + " stopped");
		isOn = false;
	}
	
	public void voltageSupply(String speedType){
		//0 1 N M H
		switch(speedType.toUpperCase()){
			case "0" :
			off();
			break;
			case "1" :
			on();
			break;
			case "N":
			rotate("Normal");
			break;
			case "M":
			rotate("Medium");
			break;
			case "H":
			rotate("High");
			break;
			default:
			System.out.println("Invalid input");
		}
	}
	public void rotate(String speedType){
		System.out.println(this + " rotating with " + speedType + " speed");
	}
}
class FanRegulator{
	private int regulateValue = 0;
	private Fan fan;
	public void attached(Fan fan){
		this.fan = fan;
	}
	public void disattached(){
		this.fan = null;
	}
	public void regulate(Scanner sc){
		System.out.println("Enter regulator value: ");
		regulateValue = sc.nextInt();
		if(fan != null){
				switch(regulateValue){
				case 0 :
				fan.voltageSupply("0");
				break;
				case 1 :
				fan.voltageSupply("1");
				break;
				case 2:
				fan.voltageSupply("n");
				break;
				case 3:
				fan.voltageSupply("m");
				break;
				case 4:
				fan.voltageSupply("h");
				break;
				default:
				System.out.println("Invalid input");
			}
			for(int i = regulateValue+1; i<=5; i++){
				// clock wise 0 1 2 3 4 0 1 2 3
				if(regulateValue == 5){
					regulateValue = 0;
					System.out.println("Speed reset!");
					fan.voltageSupply("0");
				}
				switch (i) {
					case 1: fan.voltageSupply("1"); break;
					case 2: fan.voltageSupply("n"); break;
					case 3: fan.voltageSupply("m"); break;
					case 4: fan.voltageSupply("h"); break;
				}
			}
		}else{
			System.out.println("No Fan attached "+ fan);
		}
	}
}
public class FanRequest{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Fan fan1 = new Fan("Havells",5000.00);
		Fan fan2 = new Fan("Bajaj",4000.00);
		FanRegulator r = new FanRegulator();
		
		r.attached(fan1);
		r.regulate(sc);
		
	}
}