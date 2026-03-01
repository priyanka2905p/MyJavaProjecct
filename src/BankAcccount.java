public class BankAcccount {
    private double balance;
    private String uname;
    private static int accountCounter=1001;
    private int acno;
    BankAcccount(String uname,double Inibalance){
        this.uname=uname;
        this.acno=accountCounter++;
        this.balance=Inibalance;
    }
    public int getAcno(){
        return acno;
    }
    public String getUname(){
        return uname;
    }
    public synchronized void withdraw(double amount){
        System.out.println(Thread.currentThread().getName() + " Trying to Withdraw : "+amount);
         if (amount <= 1000){
            System.out.println("Amount is InSuffiecent");
            try {
                wait();
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }

        }
        else{
            balance-=amount;
            System.out.println(amount+ "  amount is didected from  account : "+acno);
            System.out.println(uname+ " Your Withdrwal is successfull. Remaining Balance : "+balance);
        }
    }

    public synchronized void deposit(double amount){
        System.out.println(Thread.currentThread().getName()+" depositing : "+amount);
        if (amount==0){
            System.out.println("Enter a valid amount");
        }else {
            balance+=amount;
            System.out.println(amount+" amount is deposited in "+acno+" account number ");
            System.out.println(uname+" Your Updated Account Balance is : "+balance);
            notify();
        }
    }

    public void checkDetails(){
        System.out.println("---------Account Details--------");
        System.out.println("Username : "+ uname);
        System.out.println("Account Number : "+acno);
        System.out.println("Balance : "+balance);
    }
    public double getBalance(){
        return balance;
    }
}
