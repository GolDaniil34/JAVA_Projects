import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        scan.useLocale(Locale.US);

        System.out.println("Please enter your card number and PIN");

        int cardNumber;
        System.out.print("Card number: ");
        if (!scan.hasNextInt()) {
            System.out.print("\nInvalid card number\n");
            return;
        }
        cardNumber = scan.nextInt();
        if (!(cardNumber >= 0 && cardNumber <= 99999)) {
            System.out.println("Invalid card number");
            return;
        }

        int PINCode;
        System.out.print("PIN code: ");
        if (!scan.hasNextInt()) {
            System.out.print("\nInvalid PIN code\n");
            return;
        }
        PINCode = scan.nextInt();
        if (!(PINCode >= 0 && PINCode <= 999)) {
            System.out.println("Invalid PIN code");
            return;
        }

        Account correctAccount = new Account(12345, 999, "10000.00", BankType.AUM);

        if (!(correctAccount.getCardNumber() == cardNumber) || !(correctAccount.getPINCode() == PINCode)) {
            System.out.println("Access error");
            return;
        }

        CashMachine cashMachine = new CashMachine();

        BigDecimal depositAmount;
        System.out.print("Enter the deposit amount: ");
        String depositAmountString = scan.next();
        try {
            depositAmount = new BigDecimal(depositAmountString);
        } catch (Exception e) {
            System.out.print("\nInvalid deposit amount\n");
            return;
        }

        BigDecimal totalBalance = cashMachine.depositing(correctAccount.getBalance(), depositAmount);
        totalBalance = totalBalance.setScale(2, RoundingMode.HALF_UP);
        System.out.println("Current balance: " + totalBalance);

        BigDecimal withdrawAmount;
        System.out.print("Enter the withdrawal amount: ");
        String withdrawAmountString = scan.next();
        try {
            withdrawAmount = new BigDecimal(withdrawAmountString);
        } catch (Exception e) {
            System.out.print("\nInvalid withdrawal amount\n");
            return;
        }

        totalBalance = cashMachine.withdrawal(totalBalance,withdrawAmount,correctAccount.getBankType());
        totalBalance = totalBalance.setScale(2, RoundingMode.HALF_UP);
        System.out.println("Current balance: " + totalBalance);
    }
}
