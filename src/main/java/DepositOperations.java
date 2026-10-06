import java.math.BigDecimal;

public interface DepositOperations {
    BigDecimal depositing(BigDecimal currentBalance, BigDecimal depositAmount);
}
