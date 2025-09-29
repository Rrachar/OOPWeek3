import java.util.Scanner;
public class MainApp {
    public static void main(String[] args) {
        //setup scanner
        Scanner sc = new Scanner(System.in);

        //get operation
        System.out.println("Please enter an operation: ");
        String operation = sc.nextLine();
        System.out.println(operation);

    }
}
