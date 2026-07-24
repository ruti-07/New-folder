import java.util.Scanner;

class Number {
    int num;

    // Constructor
    Number(int n) {
        num = n;
    }

    // Member function
    void checkNumber() {
        if (num > 0) {
            System.out.println("The number is Positive.");
        } else if (num < 0) {
            System.out.println("The number is Negative.");
        } else {
            System.out.println("The number is Zero.");
        }
    }
}

public class PositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // Calling constructor
        Number obj = new Number(n);

        // Calling member function
        obj.checkNumber();

        sc.close();
    }
}