import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Payment> payments = new ArrayList<>();

        CashOnDelivery cod = new CashOnDelivery(2500, "LKR", "123, Temple Road, Kandy");
        BankTransfer bt = new BankTransfer(10000, "LKR", "BOC", "123456789", "REF5678");
        CreditCardPayment ccp = new CreditCardPayment(
                5000, "LKR", "1111-2222-3333-4444",
                "Nimal Perera", "12/28", 100000);
        DebitCardPayment dcp = new DebitCardPayment(
                3000, "LKR", "5555-6666-7777-8888",
                "Nimal Perera", "11/27", 8000);

        payments.add(cod);
        payments.add(bt);
        payments.add(ccp);
        payments.add(dcp);

        for (Payment p : payments) {
            p.processPayment();
            p.generateReceipt();
            System.out.println("----------------------------------");
        }

        System.out.println("All payments processed successfully!");
    }
}
