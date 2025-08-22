
public class CheckingAccount {
    public double balance;
    public double interesRate;
    public String name;

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interesRate);
        System.out.println("Interest Earned : " + (balance * interesRate));
        System.out.println("-----------------------------");
        System.out.println("Total Balance Setelah Interest" + (balance + (balance * interesRate)));
        System.out.println("-----------------------------");
        System.out.println("Terima Kasih Telah Menggunakan Layanan Kami");

    }
}
