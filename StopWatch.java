import java.util.Scanner;

public class StopWatch {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter timeline in seconds: ");
        int n = sc.nextInt();

        for (int i = n; i >= 0; i--) {
            System.out.print("\r" + i + " "); 
            Thread.sleep(1000);               
        }

        System.out.println("\nSTOP!!");	
    }
}
