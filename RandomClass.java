// import java.util.Date;
// public class RandomDemo1{
	// public static void main(String args[]){
		// Date currentDateAndTime = new Date();
		// System.out.println(currentDateAndTime);
		Fri Jun 20 10:17:50 IST 2025
		// System.out.println(Math.random());//0.544545456
		// System.out.println((int)Math.random()*1000);//0-999
		
		// int i = (int)(Math.random()*10)%2;
		// boolean r = i == 0? true:false;
		// System.out.println(i); // 6
		// System.out.println(r); //true
		
	// }
// }
// Math.random() * 10 
// Math.random() double 0.0 - 1.0

// java.util.Random class
	
	// import java.util.Random;
	// java.util.Random rand = new java.util.Random();
	
	// rand.nextByte();//-128 to 127
	// rand.nextShort();//-32768 to 32767
	// rand.nextInt();//-2147483648 to 2147483647
	// rand.nextLong();//
	// rand.nextFloat();
	// rand.nextDouble();
	// rand.nextBoolean();// true false
	
import java.util.Random;
class RandomClass{
	public static void main(String args[]){
		Random rand = new Random();
		System.out.println("Int: "+rand.nextInt());
		System.out.println("Long: "+rand.nextLong());
		System.out.println("Double: "+rand.nextDouble());
		System.out.println("Float: "+rand.nextFloat());
		System.out.println("Byte: "+(byte)rand.nextInt());
		System.out.println("Boolean: "+rand.nextBoolean());
		System.out.println("Short: "+(short)rand.nextInt());
		
		
		System.out.println("Int: "+rand.nextInt(5));
		System.out.println("Int: "+rand.nextInt(10)+1);
		
		
		String otp = "";
		for(int i = 1; i<=4; i++){
			int digit = rand.nextInt(10);
			otp = otp + digit;
		}
		System.out.println("4 digit otp: "+ otp);
		
		
		String charOtp = "";
		for(int i = 1; i<=4; i++){
			char characters = (char)(rand.nextInt(26)+65);
			charOtp = charOtp + characters;
		}
		System.out.println("4 digit character otp: "+ charOtp);
		
		
		String upperLowerOtp = "";
		for(int i = 1; i<=4; i++){
			char upperLowerCheck;
			// if(rand.nextBoolean())
				// upperLowerCheck = (char)(rand.nextInt(26)+65);
			// else
				// upperLowerCheck = (char)(rand.nextInt(26)+97);
			
			upperLowerCheck = rand.nextBoolean()?((char)(rand.nextInt(26)+65)):((char)(rand.nextInt(26)+97));
			
			upperLowerOtp = upperLowerOtp + upperLowerCheck;
		}
		System.out.println("4 digit character otp: "+ upperLowerOtp);
		
		
		String upperLowerDigit = "";
		for (int i = 1; i <= 4; i++) {
            int check = rand.nextInt(3);
            if (check == 0) {
                int number = rand.nextInt(10);
                upperLowerDigit += number;
            } else if (check == 1) {
                char upperCharacter = (char) (rand.nextInt(26) + 65);
                upperLowerDigit += upperCharacter;
            } else {
                char lowerCharacter = (char) (rand.nextInt(26) + 97);
                upperLowerDigit += lowerCharacter;
            }
        }
        System.out.println("4-character OTP: " + upperLowerDigit);
	}
}