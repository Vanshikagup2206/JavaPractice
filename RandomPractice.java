// Task 1 :: Flip a coin "Head" "Tails"
// Task 2 :: Random 6-digit OTP Number
// Task 3 :: Random 6-digit OTP UpperLetter
// Task 4 :: Random 6-digit OTP LowerLetter
// Task 5 :: Random 6-digit OTP Number + UpperLetter
// Task 6 :: Random 6-digit OTP Number + LowerLetter
// Task 7 :: Random 6-digit OTP Number + LowerLetter + UpperLetter
// Task 8 :: Create one array of student name and randomly pick and declare you are winner of a lucky draw

class RandomPractice{
	public static void main(String args[]){
		String[] coin = {"head","tail"};
		System.out.println("Coin flipped: " + coin[(int)(Math.random()*coin.length)]);
		System.out.println("Coin flipped: " + coin[(int)(Math.random()*coin.length)]);
		System.out.println("Coin flipped: " + coin[(int)(Math.random()*coin.length)]);
		System.out.println("Coin flipped: " + coin[(int)(Math.random()*coin.length)]);
		System.out.println("Coin flipped: " + coin[(int)(Math.random()*coin.length)]);
		System.out.println("Coin flipped: " + coin[(int)(Math.random()*coin.length)]);
		System.out.println("Coin flipped: " + coin[(int)(Math.random()*coin.length)]);
		
		// 6 digit number
		int max = 999999, min = 100000;
		System.out.println("Random 6-digit no: " + (int)(Math.random()*(max-min)+min));
		System.out.println("Random 6-digit no: " + (int)(Math.random()*(max-min)+min));
		System.out.println("Random 6-digit no: " + (int)(Math.random()*(max-min)+min));
		System.out.println("Random 6-digit no: " + (int)(Math.random()*(max-min)+min));
		
		// 6 digit uppercase
		System.out.println("Random 6-digit uppercase: "+ 
		(char)((int)(Math.random()*26)+65)+ 
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65));
		System.out.println("Random 6-digit uppercase: " + 
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65));
		System.out.println("Random 6-digit uppercase: " +
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65));
		System.out.println("Random 6-digit uppercase: " +
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65));
		System.out.println("Random 6-digit uppercase: " + 
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65)+
		(char)((int)(Math.random()*26)+65));
		
		
		// 6 digit lowercase
		System.out.println("Random 6-digit lowercase: " + 
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97));
		System.out.println("Random 6-digit lowercase: " + 
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97));
		System.out.println("Random 6-digit lowercase: " + 
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97));
		System.out.println("Random 6-digit lowercase: " + 
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97)+
		(char)((int)(Math.random()*26)+97));
		
		//otp with uppercase and numbers
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
		System.out.println("Uppercase and number otp: "+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length())));
		System.out.println("Uppercase and number otp: "+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length())));
		System.out.println("Uppercase and number otp: "+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length())));
		System.out.println("Uppercase and number otp: "+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length()))+
		chars.charAt((int)(Math.random() * chars.length())));
		
		// lowercase and number otp
		
		String lowerChars = "abcdefghijklmnopqrstuvwxyz1234567890";
		System.out.println("Uppercase and number otp: "+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length())));
		System.out.println("Uppercase and number otp: "+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length())));
		System.out.println("Uppercase and number otp: "+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length())));
		System.out.println("Uppercase and number otp: "+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length()))+
		lowerChars.charAt((int)(Math.random() * lowerChars.length())));
		
		//lowercase, uppercase and numbers
		String lowerUpperChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890";
		System.out.println("Uppercase, lowercase and number otp: "+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length())));
		System.out.println("Uppercase, lowercase and number otp: "+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length())));
		System.out.println("Uppercase, lowercase and number otp: "+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length()))+
		lowerUpperChars.charAt((int)(Math.random() * lowerUpperChars.length())));
		
		//lucky draw
		String[] student = {"Vanshika","Tanveer","Harshdeep"};
		System.out.println("Winner is: " + student[(int)(Math.random()*student.length)]);
		System.out.println("Winner is: " + student[(int)(Math.random()*student.length)]);
		System.out.println("Winner is: " + student[(int)(Math.random()*student.length)]);
		System.out.println("Winner is: " + student[(int)(Math.random()*student.length)]);
		
		
		int randomNum = (int)(Math.random() * 10);
		if(randomNum%2 == 0){
			System.out.println("Random no: "+ randomNum + " 0");
		}else{
			System.out.println("Random no: "+ randomNum + " 1");
		}
		
	}
}