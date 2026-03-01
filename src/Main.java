import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {


        Scanner s=new Scanner(System.in);
        System.out.println("******* Welcome To Pihu bank *******");
        Thread.sleep(2000);
        System.out.println("Enter Your Username To create account");
        String username=s.nextLine();
        System.out.println("Enter your Intial Balance : ");
        double inibalance=s.nextDouble();

        BankAcccount bank=new BankAcccount(username,inibalance);
        System.out.println("Account created Successfully ! ");
        System.out.println(username+" Your Account number is : "+bank.getAcno());
        while (true) {
            Thread.sleep(1000);
            System.out.println("Choose one option : ");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Account Details");
            System.out.println("4. Exit");

            int choice=s.nextInt();
            if (choice==1){
                System.out.println("Enter amount to Deposit : ");
                double amount=s.nextDouble();
                Thread.sleep(1000);
                Thread t=new Thread(new TransactionTask(bank, amount,true));
                t.setName("Deposit-Thread");
                t.start();
            } else if (choice==2) {
                System.out.println("Enter Amount to Withdraw : ");
                double amount=s.nextDouble();
                Thread.sleep(1000);
                Thread t=new Thread(new TransactionTask(bank, amount,false));
                t.setName("Withdraw-Thread");
                t.start();
            } else if (choice==3) {
                bank.checkDetails();
            } else if (choice==4) {
                System.out.println("Thankyou for visiting pihu Bank ");
                break;
            }else {
                System.out.println("Invalid choice");
            }
        }
        s.close();
    }
}