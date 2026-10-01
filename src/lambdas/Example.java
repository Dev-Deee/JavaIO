package lambdas;

import java.math.BigDecimal;
import java.util.Comparator;

public class Example {
    static void main(String[] args) {
        Comparator<BigDecimal> comparator = (a,b) -> {
            if (a.doubleValue() == b.doubleValue()) {
                return 0;
            }
            else if (b.doubleValue() > a.doubleValue()) {
                return -1;
            }
            else {
                return 1;
            }
        };
        int result = comparator.compare(BigDecimal.valueOf(3000), BigDecimal.valueOf(5000));
        System.out.println(result);
    }
}
