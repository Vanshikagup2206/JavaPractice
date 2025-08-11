import java.util.*;

class IdGenerator {
	private static long sno = 1001;
	public static long getId() {
		return sno++;
	}
}
class User{
	private long id;
	private String name;
	private String gender;
	private String mobile;
	
	private final int[] userGameNumberList = new int[5];
	private int totalMatchedNumber;
	private static int[] randomNumberList;
	private static int[] commonPool;
	
	Random random = new Random();
	
	public void setUserId(){
		this.id = IdGenerator.getId();
	}
	
	public void setUserDetails(Scanner sc){
		System.out.println("Enter name: ");
		this.name = sc.nextLine();
		System.out.println("Enter Gender: ");
		this.gender = sc.nextLine();
		System.out.println("Enter MobileNumber: ");
		this.mobile = sc.nextLine();
	}
	
	public void getUserDetails(){
		System.out.println("Name: " + name + " Gender: " + gender + " Mobile: " + mobile);
	}
	
	public void generateCommonPool(){
		commonPool = new int[20];
		int commonPoolIndex = 0;
		while(commonPoolIndex < 20){
			int num = random.nextInt(100)+1;
			boolean exist = false;
			for(int i = 0; i< commonPoolIndex; i++){
				if(commonPool[i] == num){
					exist = true;
					break;
				}
			}
			if(!exist){
				commonPool[commonPoolIndex] = num;
				commonPoolIndex++;
			}
		}
		System.out.println("Common Pool: " + Arrays.toString(commonPool));
	}
	
	public void generateRandomList(){
		randomNumberList = new int[5];
		int randomIndex = 0;
		while(randomIndex < 5){
			int index = random.nextInt(commonPool.length);
			boolean exists = false;
			for(int i = 0; i < randomIndex; i++){
				if(randomNumberList[i] == commonPool[index]){
					exists = true;
					break;
				}
			}
			if(!exists){
				randomNumberList[randomIndex] = commonPool[index];
				randomIndex++;
			}
		}
	}
	
	public void setUserNumberList(Scanner sc) {
		System.out.println("Enter 5 numbers from the common pool: ");
		int i = 0;
		while (i < 5) {
			System.out.print("Enter number " + (i + 1) + ": ");
			int num = sc.nextInt();

			boolean inPool = false;
			for (int k = 0; k < commonPool.length; k++) {
				if (commonPool[k] == num) {
					inPool = true;
					break;
				}
			}

			boolean alreadyEntered = false;
			for (int j = 0; j < i; j++) {
				if (userGameNumberList[j] == num) {
					alreadyEntered = true;
					break;
				}
			}

			if (inPool && !alreadyEntered) {
				userGameNumberList[i] = num;
				i++;
			} else {
				System.out.println("Invalid input. Must be from pool and not repeated.");
			}
		}
		System.out.println("User Number List: " + Arrays.toString(userGameNumberList));
	}
	
	public void matchNumberList(){
		for(int i = 0; i<5; i++){
			for(int j = 0; j<5; j++){
				if(randomNumberList[i] == userGameNumberList[j]){
				totalMatchedNumber++;
				}
			}
		}
		System.out.println("Random Numberlist: " + Arrays.toString(randomNumberList));
		if(totalMatchedNumber == 5){
			System.out.println(id + " " + name + " " + gender + " " + "You win!!");
		}else{
			System.out.println(id + " " + name + " " + gender + " " + "You lost!!");
		}
	}
}
public class MatchRandomNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		User user = new User();
		user.setUserId();
		user.setUserDetails(sc);
		user.getUserDetails();
		user.generateCommonPool();
		user.generateRandomList();
		user.setUserNumberList(sc);
		user.matchNumberList();
	}
}