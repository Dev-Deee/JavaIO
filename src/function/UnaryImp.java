package function;

import java.util.function.UnaryOperator;

public class UnaryImp {
    public static void main(String[] args) {
        UnaryOperator<String> operator = String::toUpperCase;
        System.out.println(operator.apply("food"));
    }
}
