package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamExample {
    static void main(String[] args) {
//        List<Integer> numbers = Arrays.asList(100, 20, 3, 4, -10, 55, 6, 17, 8, 9, -10);
//        numbers.stream()
//                .sorted()
//                .forEach((Integer number) -> {
//                    number = number * number;
//                    System.out.println(number);
//                });


        List<Integer> numbers = Arrays.asList(17, 100, 20, 3, 4, -10, 55, 6, 17, 8, 9, -10);
        List<Integer> nums = new ArrayList<>();
        numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .forEach((Integer number) -> {
                    nums.add(number);
                });
        System.out.println(nums);
    }
}
