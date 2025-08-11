import java.util.*;

abstract class Vehicle{
	String vehicleNumber;
	String model;
	double baseRatePerDay;
	Vehicle(String vehicleNumber, String model, double baseRatePerDay){
		this.vehicleNumber = vehicleNumber;
		this.model = model;
		this.baseRatePerDay = baseRatePerDay;
	}
	abstract double calculateRent(int days);
	void showDetails(){
		System.out.println("VehicleNumber: " + vehicleNumber + " Model: " + model + " BaseRatePerDay: " + baseRatePerDay);
	}
}
class Car extends Vehicle{
	boolean luxury;
	double carRent;
	Car(String vehicleNumber, String model, double baseRatePerDay, boolean luxury) {
        super(vehicleNumber, model, baseRatePerDay);
        this.luxury = luxury;
    }
	double calculateRent(int days){
		if(luxury == true){
			carRent = (baseRatePerDay * days) + 3000;
		}else{
			carRent = (baseRatePerDay * days);
		}
		return carRent;
	}
}
class Bike extends Vehicle{
	int engineCapacity;
	double bikeRent;
	Bike(String vehicleNumber, String model, double baseRatePerDay, int engineCapacity) {
        super(vehicleNumber, model, baseRatePerDay);
        this.engineCapacity = engineCapacity;
    }
	double calculateRent(int days){
		if(engineCapacity > 250){
			bikeRent = (baseRatePerDay * days) + 500;
		}else{
			bikeRent = (baseRatePerDay * days);
		}
		return bikeRent;
	}
}
class Truck extends Vehicle{
	double loadCapacity;
	Truck(String vehicleNumber, String model, double baseRatePerDay, double loadCapacity) {
        super(vehicleNumber, model, baseRatePerDay);
        this.loadCapacity = loadCapacity;
    }
	double calculateRent(int days){
		double truckRent = (baseRatePerDay * days)*(loadCapacity * 10);
		return loadCapacity;
	}
}
public class RentalSystem{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();
		
		vehicles.add(new Car("CAR001", "Honda City", 1500, true));
		vehicles.add(new Car("CAR002", "Maruti", 1500, false));
        vehicles.add(new Bike("BIKE001", "Yamaha R15", 500, 155));
        vehicles.add(new Bike("BIKE001", "Kawasaki", 800, 200));
        vehicles.add(new Truck("TRUCK001", "Tata Ace", 2500, 5.0));
        vehicles.add(new Truck("TRUCK001", "Eicher", 3000, 8.0));
		
		while (true) {
            System.out.println("===== Vehicle Rental Menu =====");
            System.out.println("1. View all vehicles");
            System.out.println("2. Rent a vehicle");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
			sc.nextLine();

            switch (choice) {
				case 1:
				for (Vehicle v : vehicles) {
                    v.showDetails();
                }
                break;
				case 2:
				System.out.print("Enter vehicle number: ");
                String vNum = sc.nextLine();
                boolean found = false;
                    for (Vehicle v : vehicles) {
                        if (v.vehicleNumber.equalsIgnoreCase(vNum)) {
                            System.out.print("Enter number of days to rent: ");
                            int days = sc.nextInt();
                            double cost = v.calculateRent(days);
                            System.out.println("Total Rent: " + cost);
                            found = true;
                            break;
                        }
                    }
                    if (!found) 
						System.out.println("Vehicle not found.");
                    break;
				case 3:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
			}
		}
	}
}