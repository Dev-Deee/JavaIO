
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class TransactionService {
    List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction, Path filePath) {
        transactions.add(transaction);
        String json = listToJson(transactions);
        writeDataToFile(json, filePath);
    }

    private static String toJson(Transaction t) {
        return "{" +
                "\"id\":" + t.getId() + "," +
                "\"name\":\"" + t.getName() + "\"," +
                "\"amount\":\"" + t.getAmount() + "\"," +
                "\"createdAt\":\"" + t.getCreatedAt() + "\"," +
                "\"referenceNumber\":\"" + t.getReferenceNumber() + "\"" +
                "}";
    }

    private static String listToJson(List<Transaction> transactions) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Transaction transaction : transactions) {
        stringBuilder.append(toJson(transaction));
        stringBuilder.append(System.lineSeparator());
        }
        return stringBuilder.toString();
    }

    public static void writeDataToFile(String text, Path filePath) {
        try {
            Files.write(filePath,text.getBytes(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public BigDecimal calculateTotalAmount(List<Transaction> transaction) {
        BigDecimal totalAmount = BigDecimal.ZERO;
        for(Transaction trans : transaction){
           totalAmount = totalAmount.add(trans.getAmount());
        }
        return totalAmount;
    }
}
