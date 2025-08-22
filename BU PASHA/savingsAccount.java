public class savingsAccount {
    public double balance;
    public double interesRate = 0.01;
    public String name;

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interesRate);

    }

    public void deposit(int x){
        balance += x;
        
        if(x >0.0) {
            balance+=x;
            System.out.println("Deposit Berhasil.Saldo baru :"+ balance);
        } else {
            System.out.println("Jumlah Deposit Tidak Boleh Negatif");
        }
  }

    public void withdraw(double x) {
        if (x<0.0) {
            System.out.println("Peringatan");
        } else if (x>balance) {
            System.out.println("Peringatan Saldo TIdak Mencukupi Untuk Penarikan!!");
        }else {
            balance -= x;
            System.out.println("Penarikan Berhasil.Saldo Baru: "+balance);
        }
    }

    public double getBalance() {
        return balance;

    }
}