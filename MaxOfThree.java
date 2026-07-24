import java.util.Scanner;

class Maximum {
    int a, b, c;

    // Constructor
    Maximum(int x, int y, int z) {
        a = x;
        b = y;
        c = z;
    }

    // Member function
    void findMax() {
        if (a >= b && a >= c) {
            System.out.println("Maximum number = " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Maximum number = " + b);
        } else {
            System.out.println("Maximum number = " + c);
        }
    }
}

public class MaxOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int x = sc.nextInt();

        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        System.out.print("Enter third number: ");
        int z = sc.nextInt();

        // Calling constructor
        Maximum obj = new Maximum(x, y, z);

        // Calling member function
        obj.findMax();

        sc.close();
    }
}