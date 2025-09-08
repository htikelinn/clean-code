package calculator;
import java.util.HashMap;
import java.util.Map;

public class CleanCalculator {
    private Map<String, Operation> operations = new HashMap<>();

    public CleanCalculator(){
        operations.put("add", new Addition());
        operations.put("sub", new Subtraction());
        operations.put("mul", new Multiplication());
        operations.put("div", new Division());
        operations.put("mod", new Modulo());
    }
    public int calculate(int a, int b, String operation){
        Operation op = operations.get(operation);
        if(op == null){
            throw new UnsupportedOperationException("Unsupported Operation: " + operation);
        }
        return op.perform(a, b);
    }
    public static void main(String[] args) {
        CleanCalculator calculator = new CleanCalculator();
        System.out.println("Addition: " + calculator.calculate(10, 5, "add"));
        System.out.println("Subtraction: " + calculator.calculate(10, 5, "sub"));
        System.out.println("Multiplication: " + calculator.calculate(10, 5, "mul"));
        System.out.println("Division: " + calculator.calculate(10, 5, "div"));    
        System.out.println("Modulo: " + calculator.calculate(10, 5, "mou"));
    }
}