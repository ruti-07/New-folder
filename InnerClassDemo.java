class Outer {
    int x = 10;

    // Inner Class
    class Inner {
        void display() {
            System.out.println("Value of x = " + x);
        }
    }
}

public class InnerClassDemo {
    public static void main(String[] args) {
        // Create object of Outer class
        Outer obj1 = new Outer();

        // Create object of Inner class
        Outer.Inner obj2 = obj1.new Inner();

        // Call member function
        obj2.display();
    }
}