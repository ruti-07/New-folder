import java.util.Scanner;

public class OddEven {
    int number;
    void checkOddEven() {
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OddEven obj = new OddEven();
        System.out.print("Enter a number: ");
        obj.number = scanner.nextInt();
        obj.checkOddEven();
        scanner.close();
    }
}
