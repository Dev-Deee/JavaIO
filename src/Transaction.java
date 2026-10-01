import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class Transaction {
    private long id;
    private String name;
    private BigDecimal amount;
    private LocalDate createdAt;
    private UUID referenceNumber ;

    public Transaction(
            long id,
            String name,
            BigDecimal amount,
            LocalDate createdAt,
            UUID referenceNumber) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.createdAt = createdAt;
        this.referenceNumber = referenceNumber;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public UUID getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(UUID referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", amount=" + amount +
                ", referenceNumber=" + referenceNumber +
                '}';
    }
}
