import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int secret = 5;
        Scanner sc = new Scanner(System.in);
        int guess = 0;
        while (guess != secret) {
            System.out.println("Enter a guess:");
            guess = sc.nextInt();
            if (guess == secret) {
                System.out.println("correct!");
            } else {
                System.out.println("Try again!");
            }
        }
        sc.close();
    }
}