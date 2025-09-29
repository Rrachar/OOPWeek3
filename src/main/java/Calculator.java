public class Calculator {
    public Calculator() {
    }
    public int power(int base, int exponent) {
        int result = 1;
        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }
        return result;
    }
    //subtraction
    public int subtract(int firstNum, int secondNum) {
        return firstNum - secondNum;
    }
    //multiplication
    public int multiply(int firstNum, int secondNum) {
        return firstNum * secondNum;
    }
    //division
    public int divide(int firstNum, int secondNum) {
        return firstNum / secondNum;
    }
    //addition
    public int add(int firstNum, int secondNum) {
        return firstNum + secondNum;
    }
}
