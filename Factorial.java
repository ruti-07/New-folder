class Factorial {
    int number = 5;   // Constant value

    // Member function
    long findFactorial() {
        long fact = 1;

        for (int i = 1; i <= number; i++) {
            fact *= i;
        }

        return fact;
    }

    public static void main(String[] args) {
        Factorial obj = new Factorial();

        long result = obj.findFactorial();

        System.out.println("Factorial of " + obj.number + " is: " + result);
    }
}