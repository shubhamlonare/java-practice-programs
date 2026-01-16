package Practice;

class Account{
    private String accountHolder;
    private int AccountBalance;

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public int getAccountBalance() {
        return AccountBalance;
    }

    public void deposit(int amount){
        AccountBalance = AccountBalance + amount;
    }

    public void withdraw(int amount){
        AccountBalance = AccountBalance - amount;
    }
}

public class MainApp7
{

    public static void main(String[] args) {
        Account acc = new Account();

        acc.deposit(5000);
        acc.setAccountHolder("shubham");
        System.out.println(acc.getAccountHolder());
        System.out.println(acc.getAccountBalance());

    }
}
