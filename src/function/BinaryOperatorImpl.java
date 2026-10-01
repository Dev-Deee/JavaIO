package function;

import java.util.function.BinaryOperator;

public class BinaryOperatorImpl {
    public static void main(String[] args) {
        BinaryOperator <String> binaryOperator = (text1, text2) -> text1 + text2;
        System.out.println(binaryOperator.apply("Hello ", "my dear"));
    }
}
