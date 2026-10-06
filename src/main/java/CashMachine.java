import java.math.BigDecimal;
import java.math.RoundingMode;

public class CashMachine implements WithdrawalOperations, DepositOperations {
    public BigDecimal depositing(BigDecimal currentBalance, BigDecimal depositAmount) {
        if (depositAmount == null || depositAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return currentBalance;
        }

        BigDecimal finalBalance = currentBalance.add(depositAmount);
        finalBalance = finalBalance.setScale(2, RoundingMode.HALF_UP);
        return finalBalance;
    }

    public BigDecimal withdrawal(BigDecimal currentBalance, BigDecimal withdrawAmount, BankType bankType) {
        BigDecimal commission = applyCommission(withdrawAmount, bankType);
        BigDecimal totalAmount = withdrawAmount.add(commission);

        if (totalAmount.compareTo(currentBalance) > 0) {
            System.out.println("Insufficient funds in the account");
            return currentBalance;
        }

        currentBalance = currentBalance.subtract(totalAmount);
        currentBalance = currentBalance.setScale(2, RoundingMode.HALF_UP);
        return currentBalance;
    }
}
