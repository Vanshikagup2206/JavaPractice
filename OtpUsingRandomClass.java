// Task 1
// 33–47 :  ! " # $ % & ' ( ) * + , - . /
// 58–64 :  : ; < = > ? @
// 91–96 :  [ \ ] ^ _ `
// 123–126: { | } ~

// 4 Digit OTP = $g6%
// 4 Digit OTP = AgA1
// 6 Digit OTP = A%dA6@

import java.util.Random;

class OtpUsingRandomClass{
	public static void main(String args[]){
		Random rand = new Random();
		// 4 digit otp
		
		String mixOtp = "";
		for (int i = 1; i <= 4; i++) {
            int check = rand.nextInt(8);
            if (check == 0) {
                int number = rand.nextInt(10);
                mixOtp += number;
            } else if (check == 1) {
                char upperCharacter = (char) (rand.nextInt(26) + 65);
                mixOtp += upperCharacter;
            } else if (check == 2) {
                char lowerCharacter = (char) (rand.nextInt(26) + 97);
                mixOtp += lowerCharacter;
            } else if (check == 3) {
                char specialCharacter1 = (char) (rand.nextInt(15) + 33);
                mixOtp += specialCharacter1;
            } else if (check == 4) {
                char specialCharacter2 = (char) (rand.nextInt(7) + 58);
                mixOtp += specialCharacter2;
            } else if (check == 5) {
                char specialCharacter3 = (char) (rand.nextInt(6) + 91);
                mixOtp += specialCharacter3;
            } else {
                char specialCharacter4 = (char) (rand.nextInt(4) + 123);
                mixOtp += specialCharacter4;
            }
        }
        System.out.println("4-character OTP: " + mixOtp);
		
		// 6 digit otp
		
		String mixSixDigitOtp = "";
		for (int i = 1; i <= 6; i++) {
            int checkNumber = rand.nextInt(8);
            if (checkNumber == 0) {
                int digit = rand.nextInt(10);
                mixSixDigitOtp += digit;
            } else if (checkNumber == 1) {
                char upperChar = (char) (rand.nextInt(26) + 65);
                mixSixDigitOtp += upperChar;
            } else if (checkNumber == 2) {
                char lowerChar = (char) (rand.nextInt(26) + 97);
                mixSixDigitOtp += lowerChar;
            } else if (checkNumber == 3) {
                char specialChar1 = (char) (rand.nextInt(15) + 33);
                mixSixDigitOtp += specialChar1;
            } else if (checkNumber == 4) {
                char specialChar2 = (char) (rand.nextInt(7) + 58);
                mixSixDigitOtp += specialChar2;
            } else if (checkNumber == 5) {
                char specialChar3 = (char) (rand.nextInt(6) + 91);
                mixSixDigitOtp += specialChar3;
            } else {
                char specialChar4 = (char) (rand.nextInt(4) + 123);
                mixSixDigitOtp += specialChar4;
            }
        }
        System.out.println("4-character OTP: " + mixSixDigitOtp);
	}
}