import java.util.Scanner;
public class Name {
    String name;
    void display (){
        System.out.println("Name: " + name);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Name obj = new Name();
        System.out.print("Enter your name: ");
        obj.name = scanner.nextLine();
        obj.display();
    }
}
