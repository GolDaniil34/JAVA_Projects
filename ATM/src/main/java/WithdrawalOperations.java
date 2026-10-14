import java.math.BigDecimal;
import java.math.RoundingMode;

public interface WithdrawalOperations {
    BigDecimal withdrawal(BigDecimal currentBalance, BigDecimal withdrawalAmount, BankType bankType);

    default BigDecimal applyCommission(BigDecimal withdrawAmount, BankType bankType) {
        if (withdrawAmount == null || bankType == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal bankCommission = switch (bankType) {
            case NEO:
                yield new BigDecimal("0.01");
            case AUM:
                yield new BigDecimal("0.02");
            case VTA:
                yield new BigDecimal("0.00");
        };

        BigDecimal finalCommission = withdrawAmount.multiply(bankCommission);
        finalCommission = finalCommission.setScale(2, RoundingMode.HALF_UP);
        return finalCommission;
    }
}
