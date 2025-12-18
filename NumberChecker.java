class NumberChecker {
    // Method to check if a number is odd and throw an exception if it is
    public static void checkEven(int number) throws IllegalArgumentException {
        if (number % 2 != 0) {
            throw new IllegalArgumentException("The number is odd: " + number);
        } else {
            System.out.println("The number is even: " + number);
        }
    }

    public static void main(String[] args) {
        try {
            checkEven(4); // Even number
            checkEven(7); // Odd number (will throw exception)
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
 