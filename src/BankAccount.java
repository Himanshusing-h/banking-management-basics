import java.math.BigDecimal;

class BankAccount{
    private String accountHolder;
    private BigDecimal balance;
    BankAccount(String accountHolder,BigDecimal balance)
    {
        this.accountHolder=accountHolder;
        if (balance!=null && balance.compareTo(BigDecimal.ZERO)>=0){
            this.balance=balance;
        }
        else {
            System.out.println("invalid balance");
            this.balance=BigDecimal.ZERO;
        }

    }
    //getter
    public String getAccountHolder(){
        return accountHolder;
    }
    public BigDecimal getBalance()
    {
        return balance;
    }
    //setter
    public void setAccountHolder(String accountHolder)
    {
        this.accountHolder=accountHolder;
    }
    public void setBalance(BigDecimal balance)
    {
        if (balance!=null && balance.compareTo(BigDecimal.ZERO)>=0){
            this.balance=balance;
        }
        else {
            System.out.println("invalid balance");

        }
    }
    public void displayAccount()
    {
        System.out.println("Holder Name:-"+getAccountHolder());
        System.out.println("Balance:-"+getBalance());
    }

    public static void main(String[] args) {
//        BankAccount b1=new BankAccount("Himanshu",new BigDecimal("500"));
//        b1.displayAccount();
//        b1.setAccountHolder("Himanshu Singh");
//        b1.displayAccount();
//        b1.setBalance(new BigDecimal("4000"));
//        b1.displayAccount();
//

    }
}