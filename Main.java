
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        
        bank.addCustomer("Ömer", 1,"abc123");
        bank.addCustomer("İsmet", 2,"xy!df212");

        Customer activeCustomer = null;
        while (activeCustomer == null){

            
            activeCustomer = bank.login();
        }
       int choice;
        System.out.println("You are directing to operations menu...");
        
        do { 
        System.out.println("""
            -----------------------------------
            | Press 1 to deposit:             |
            | Press 2 to withdraw:            |
            | Press 3 to show accs' info:     |
            | Press 4 to money transfers:     |
            | Press 5 to create account:      |
            | Press 6 to delete account:      |
            | Press 0 to leave:               |
            -----------------------------------
        """);
        choice = sc.nextInt();
        
       
        switch(choice){
            case 1:
                bank.deposit(activeCustomer);
                break;

            case 2:
                bank.withdraw(activeCustomer);
                break;

            case 3:
                bank.showAccs(activeCustomer);
                break;

            
            case 4:
                bank.transfer(activeCustomer);
                break;

            case 5:
                bank.createAccount(activeCustomer);
               
                break;

            case 6:
                bank.deleteAccount(activeCustomer);
                break;
        }
    }while (choice != 0);

    }
}
