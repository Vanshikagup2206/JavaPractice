import java.util.*;

public class Acronym{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter full name: ");
		String name = sc.nextLine();
		String[] words = name.split(" ");
		String result = "";
		for(int i = 0; i < words.length - 1; i++){
			result = result + words[i].toUpperCase().charAt(0) + ".";
		}
		result = result + words[words.length - 1];
		System.out.println(name + " : " + result);
	}
	
}