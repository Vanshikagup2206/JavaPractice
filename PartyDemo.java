class Human{
	String name;
	
	Human(String name){
		this.name = name;
	}
	void drinkWater(){
		System.out.println(name + " get the water");
	}
	void eat(){
		System.out.println(name + " get the food");
	}
	void speak(){
		System.out.println(name + " is speaking");
	}
	void sit(){
		System.out.println(name + " is seated");
	}
}
class Student extends Human{
	public Student(String name){
		super(name);
	}
	void readAndWrite(){
		System.out.println("Student " + name + " is saying some words");
		System.out.println("___________________________________________");
		System.out.println(name + " can read and write");
	}
}
	
class Trainer extends Student{
	public Trainer(String name){
		super(name);
	}
	void motivate(){
		System.out.println("Trainer " + name + " is saying some words");
		System.out.println("___________________________________________");
		System.out.println(name + " can motivate using his/her training");
	}
}
	
class Singer extends Human{
	public Singer(String name){
		super(name);
	}
	void sing(){
		System.out.println("Singer " + name + " is preparing to sing");
		System.out.println("___________________________________________");
		System.out.println(name + " is singing");
	}	
}
	
class Dancer extends Human{
	public Dancer(String name){
		super(name);
	}
	void dance(){
		System.out.println("Dancer " + name + " is preparing to dance");
		System.out.println("___________________________________________");
		System.out.println(name + " is dancing");
	}
}
	
class Player extends Human{
	public Player(String name){
		super(name);
	}
	public void play(){
		System.out.println("Player " + name + " is telling about his/her sports");
		System.out.println("___________________________________________");
		System.out.println(name + " plays cricket");
	}
}
	
class Doctor extends Human{
	public Doctor(String name){
		super(name);
	}
	void checkUp(){
		System.out.println("Doctor " + name + " is saying some words");
		System.out.println("____________________________________________");
		System.out.println(name + " do checkup for each of them");
	}
}
	
class Painter extends Human{
	public Painter(String name){
		super(name);
	}
	void paint(){
		System.out.println("Painter " + name + " is saying some words");
		System.out.println("___________________________________________");
		System.out.println(name + " paint more than 20 houses");
	}
}
	
class Host extends Human{
	public Host(String name){
		super(name);
	}
		
	void hostingAction(Human guest){
		System.out.println("********************************************");
		System.out.println("Host "+name+" Meet "+guest.name);
		System.out.println("********************************************");
		guest.drinkWater();
		guest.eat();
		guest.speak();
		identify(guest);
		guest.sit();
	}
		
	// Task to identify
	void identify(Human guest){
		if(guest instanceof Trainer){
			System.out.println(guest.name+" is a trainer");
			Trainer trainer = (Trainer)guest;
			trainer.motivate();
		}else if(guest instanceof Student){
			System.out.println(guest.name+" is a student");
			Student student = (Student)guest;
			student.readAndWrite();
		}else if(guest instanceof Singer){
			System.out.println(guest.name+" is a singer");
			Singer singer = (Singer)guest;
			singer.sing();
		}else if(guest instanceof Dancer){
			System.out.println(guest.name+" is a dancer");
			Dancer dancer = (Dancer)guest;
			dancer.dance();
		}else if(guest instanceof Player){
			System.out.println(guest.name+" is a player");
			Player player = (Player)guest;
			player.play();
		}else if(guest instanceof Doctor){
			System.out.println(guest.name+" is a doctor");
			Doctor doctor = (Doctor)guest;
			doctor.checkUp();
		}else if(guest instanceof Painter){
			System.out.println(guest.name+" is a painter");
			Painter painter = (Painter)guest;
			painter.paint();
		}else{
			System.out.println(guest.name+" is a human");
		}
	}
}
	
public class PartyDemo{
	public static void main(String args[]) throws InterruptedException{
		Human guestList[]={
			new Human("Raju"),
			new Human("Rajesh"),
			new Student("Vanshika"),
			new Student("Shreya"),
			new Trainer("Ramesh"),
			new Trainer("Mohit"),
			new Singer("Karan"),
			new Singer("Arijit"),
			new Player("Shreyas"),
			new Player("Rahul"),
			new Dancer("Raghav"),
			new Dancer("Mithun"),
			new Doctor("Dr. Pandey"),
			new Painter("Gita")
		};
		// Count Total Guest 
		int count = 0;
		Host host = new Host("Mukesh");
		for(int i = 0; i < guestList.length; i++){
			host.hostingAction(guestList[i]);
			count++;
			Thread.sleep(2000);
		} 
		System.out.println("Total guests: " + count);
	}
}