import java.util.Scanner; 
public class scannerinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input Your Name:");
        String name = sc.nextLine();
        System.out.println(name);
    }
}
