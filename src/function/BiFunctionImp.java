package function;

import java.util.function.BiFunction;

public class BiFunctionImp {
    public static void main(String[] args) {
        BiFunction<String, String, Integer> bifunction = (text, name) -> text.length() + name.length();
        System.out.println(bifunction.apply("Hello", "my dear"));
    }
}
