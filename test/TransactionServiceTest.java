import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.UUID;


class TransactionServiceTest {

    @Test
    void testCanWriteTextToFile(){
        Transaction transaction = new Transaction(
                2,
                "Lord kiwi",
                new BigDecimal("50000"),
                LocalDate.now(),
                UUID.randomUUID());

        TransactionService transactionService = new TransactionService();

        String fileLocation =  "/home/semi/Desktop/Transactions/listOfTransactions.json";
        Path path = Paths.get(fileLocation);
        transactionService.addTransaction(transaction,path);
    }
}