package calculator;
public class BadCalculator {

    public int calculate(int a, int b, String operation) {
        if (operation.equals("add")) {
            return a + b;
        } else if (operation.equals("subtract")) {
            return a - b;
        } else if (operation.equals("multiply")) {
            return a * b;
        } else if (operation.equals("divide")) {
            if (b != 0) {
                return a / b;
            } else {
                throw new ArithmeticException("Cannot divide by zero");
            }
        } else {
            throw new UnsupportedOperationException("Unsupported operation");
        }
    }

    public static void main(String[] args) {
        BadCalculator calculator = new BadCalculator();
        System.out.println("Addition: " + calculator.calculate(10, 5, "add"));
        System.out.println("Subtraction: " + calculator.calculate(10, 5, "subtract"));
        System.out.println("Multiplication: " + calculator.calculate(10, 5, "multiply"));
        System.out.println("Division: " + calculator.calculate(10, 5, "divide"));
    }
}
