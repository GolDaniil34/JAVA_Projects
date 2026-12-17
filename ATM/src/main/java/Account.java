import java.math.BigDecimal;

public class Account {
    private final int cardNumber;
    private final int PINCode;
    private BigDecimal balance;
    private BankType bankType;

    public Account(int cardNumber, int PINCode, String balanceString, BankType bankType) {
        BigDecimal balance;

        try {
            balance = new BigDecimal(balanceString);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid balance");
        }

        if (!(cardNumber >= 0 && cardNumber <= 99999)) {
            throw new IllegalArgumentException("Invalid card number");
        }

        if (!(PINCode >= 0 && PINCode <= 999)) {
            throw new IllegalArgumentException("Invalid PIN code");
        }

        if (bankType == null) {
            bankType = BankType.NEO;
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid balance amount");
        }

        this.cardNumber = cardNumber;
        this.PINCode = PINCode;
        this.balance = balance;
        this.bankType = bankType;
    }

    public int getCardNumber() {
        return cardNumber;
    }

    public int getPINCode() {
        return PINCode;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public BankType getBankType() {
        return bankType;
    }

    @Override
    public String toString() {
        String info = switch(bankType) {
            case NEO: yield "[НеоКредит Банк] Карта: [" + cardNumber + "], Баланс: [" + balance + "] руб.";
            case AUM: yield "[Арум Финтех] Карта: [" + cardNumber + "], Баланс: [" + balance + "] руб.";
            case VTA: yield "[Вектор Альянс Банк] Карта: [" + cardNumber + "], Баланс: [" + balance + "] руб.";
        };
        return info;
    }
}
