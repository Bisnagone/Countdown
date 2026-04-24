import java.util.Scanner;
public class Countdown {
    public static void main(String[] args) throws InterruptedException{

        //for loop = execute some code a CERTAIN amount of times

        Scanner scanner = new Scanner(System.in);

        int countdown;

        System.out.print("Where to countdown from? ");
        countdown = scanner.nextInt();

        for (int i = countdown; i > 0; i--){
            System.out.println(i);
            Thread.sleep(1000);
        }

        System.out.println("Happy new year!");

        scanner.close();
    }
}