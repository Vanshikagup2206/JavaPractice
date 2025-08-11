import java.util.Date;

public class DigitalWatch {
    public static void main(String[] args) {
        while (true) {
            Date date = new Date(System.currentTimeMillis());
            String str = date.toString().substring(11, 19); 
            System.out.print("\r" + str); 
        }
    }
}