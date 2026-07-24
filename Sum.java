import java.util.Scanner;

public class Sum {
    Double a,b;
    void add(){
        System.out.println("Sum: "+ (a+b) );
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sum obj = new Sum();
        System.out.print("Enter first number: ");
        obj.a = scanner.nextDouble();
        System.out.print("Enter second number: ");
        obj.b = scanner.nextDouble();
        obj.add();
    }
}

