// Task 3
// dept#1___________
	// year#1___________
		// student#1 per = 94%
		// student#2 per = 84%
		// student#3 per = 44%
		// student#4 per = 52%
		// student#5 per = 86%
	// year#2___________
		// student#1 per = 94%
		// student#2 per = 84%
		// student#3 per = 44%
		// student#4 per = 52%
		// student#5 per = 86%
		// student#6 per = 86%
		// student#7 per = 66%
		// student#8 per = 76%
	// year#3___________
		// student#1 per = 94%
		// student#2 per = 84%
		// student#3 per = 44%
// dept#2___________
	// year#1___________
		// student#1 per = 94%
		// student#2 per = 84%
		// student#3 per = 44%
	// year#2___________
		// student#1 per = 94%
		// student#2 per = 84%
		// student#3 per = 44%
		// student#4 per = 52%
		// student#5 per = 86%
		// student#6 per = 86%

	// year#3___________
		// student#1 per = 94%
		// student#2 per = 84%
		// student#3 per = 44%
		// student#4 per = 44%
		// student#5 per = 54%

import java.util.Random;
class ArrayPractice{
	public static void main(String args[]){
		Random random = new Random();
		for(int i = 1; i<=3; i++){
			System.out.println("Department " + i + ":");
			for(int j = 1; j<=3; j++){
				System.out.println("Year " + j + ":");
				int studentCount = (random.nextInt(10)+1);
				for(int k = 1; k<=studentCount; k++){
					System.out.println("Student " + k + " marks: " + (random.nextInt(60)+40) + "%");
				}
			}
		}
	}
}