public class accountTes {
    public static void main(String[] args) {

        savingsAccount sa00001 = new savingsAccount();
        System.out.println("Saldo awal "+sa00001.getBalance());
        sa00001.balance = 1000;
        sa00001.name = "Mish";
        sa00001.interesRate = 0.02;
        sa00001.displayCustomer();
        sa00001.deposit(1000);
        sa00001.withdraw(500);

        System.out.println("-------------------------------------------");

        savingsAccount sa0002 = new savingsAccount();
        System.out.println("Saldo awal "+sa0002.getBalance());
        sa0002.balance = 2000;
        sa0002.name = "Bahul";
        sa0002.interesRate = 0.01;
        sa0002.displayCustomer();
        sa0002.deposit(2000);
        sa0002.withdraw(1000);

        double totalBalance = sa00001.balance + sa0002.balance;
        System.out.println("Hasil Dari Saldo"+ sa00001 +"Dan"+ sa0002 +"Adalah"+ totalBalance);
    }
}
