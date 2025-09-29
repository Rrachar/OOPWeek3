import java.util.Scanner;
public class MainApp {
    public static void main(String[] args) {
        //setup scanner
        Scanner sc = new Scanner(System.in);

        //get numbers
        System.out.println("Please enter first number: ");
        int firstNum = sc.nextInt();
        System.out.println("Please enter second number: ");
        int secondNum = sc.nextInt();

        Calculator calc = new Calculator();
        int result = calc.power(firstNum, secondNum);
        System.out.println("the result is: " + result);

        int result1 = calc.add(firstNum, secondNum);
        System.out.println("the result is: " + result1);

        int result2 = calc.subtract(firstNum, secondNum);
        System.out.println("the result is: " + result2);

        int result3 = calc.multiply(firstNum, secondNum);
        System.out.println("the result is: " + result3);

        int result4 = calc.divide(firstNum, secondNum);
        System.out.println("the result is: " + result4);



    }
}
