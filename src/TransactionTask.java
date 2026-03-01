public class TransactionTask implements Runnable{
    private BankAcccount acccount;
    private double amount;
    private boolean isDeposit;

    public TransactionTask(BankAcccount acccount,double amount,boolean isDeposit){
        this.acccount=acccount;
        this.amount=amount;
        this.isDeposit=isDeposit;
    }

    @Override
    public void run() {
        if (isDeposit){
            acccount.deposit(amount);
        }
        else acccount.withdraw(amount);
    }
}
