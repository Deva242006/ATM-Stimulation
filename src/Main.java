import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class BankAccount{
    int pin;
    double balance;

    public BankAccount(int pin, double balance) {
        this.pin = pin;
        this.balance = balance;
    }
    void checkbalance(){
        System.out.println("Your Balance is:"+balance);
    }
    void deposit(int amt){
        if (balance>0){
            balance=balance+amt;
            System.out.println("New Balance is:"+balance);
            System.out.println("Amount Deposited successfully");
        }
        else {
            System.out.println("Zero Balance");
        }

    }
    void withdraw( int wth){
        if (balance>=wth){
            balance=balance-wth;
            System.out.println("New Balance is:"+balance);
            System.out.println("Amount withdrawn successfully");
        }
        else {
            System.out.println("Insufficient Balance");
        }

    }
    void exit(){
        System.exit(0);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your pin:");
        int pin1= sc.nextInt();

        BankAccount obj=new BankAccount(1234,1000);
        if (pin1== obj.pin){
            System.out.println("Login Successful   !!!!WELCOME!!!!");
            while (true){
                System.out.println("\n------- ATM MENU -------");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                int  choice = sc.nextInt();
                if(choice>0 && choice<5){
                    switch (choice){
                        case 1:
                            obj.checkbalance();
                            break;
                        case 2:
                            System.out.print("Enter the Amount to Deposit:");
                            int amt= sc.nextInt();
                            obj.deposit(amt);
                            break;
                        case 3:
                            System.out.print("Enter the Amount to Withdraw:");
                            int wth= sc.nextInt();
                            obj.withdraw(wth);
                            break;
                        case 4:
                            obj.exit();
                            break;
                    }
                }
                else {
                    System.out.println("Entered Invalid Choice");
                    System.out.println("Please Try Again");
                }

            }
        }
        else{
            System.out.println("Invalid Pin");
            System.out.println("Please Retry Again");
        }





    }
}