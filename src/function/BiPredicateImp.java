package function;

import java.util.function.BiPredicate;

public class BiPredicateImp {
    public static void main(String[] args) {
        BiPredicate<String, String> biPredicate = String::equals;
        System.out.println(biPredicate.test("Amala", "Amala"));
    }
}
