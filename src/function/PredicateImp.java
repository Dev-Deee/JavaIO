package function;

import java.util.function.Predicate;

public class PredicateImp {
    public static void main(String[] args) {
        Predicate<Integer> predicate =( x) -> x % 2 == 0;
        System.out.println(predicate.test(4));
    }
}
