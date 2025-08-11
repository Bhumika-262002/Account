public class Main {
    public static void main(String[] args) {
        Account acc = new Account("Bhumika", 1000);

        acc.deposit(500);
        acc.withdraw(300);
        acc.withdraw(1500); // should fail due to insufficient funds

        System.out.println("\nFinal Balance: " + acc.getBalance());
        acc.printTransactionHistory();
    }
}
