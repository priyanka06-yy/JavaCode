public class DoWhileLoop{
    public static void main(String[] args) {
    // Initialize the counter
    int i = 4;
    
    // Execute the loop body at least once and then check the condition
    do {
    System.out.println("Value of i: " + i);
    
    // Increment the counter
    i++;
    } while (i <= 10);
    }
    }