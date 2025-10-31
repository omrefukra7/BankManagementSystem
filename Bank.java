import java.util.Scanner;
import java.util.ArrayList;

public class Bank {
    
    private ArrayList<Customer> customers;
    private ArrayList<Account> allAccs;
    private static ArrayList<Integer> accountIDs = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private int accountID;
    private int accountID2;
    public Bank(){

        this.customers = new ArrayList<>();
    }

    public void addCustomer(String name, int customerID, String password){
    
        customers.add(new Customer(name, customerID, password));
        System.out.println("Customer has added: "+name);
    }

    public Customer findCustomerById(int id){
        
        for(Customer c : customers){
            if(id == c.getID()){
                return c;
            }
        }
        return null;
    }

    public Customer login(){

        System.out.println("Enter your customer id: ");
        int id = sc.nextInt();
        Customer found = findCustomerById(id);
        if(found != null){
            System.out.println("Enter your password:");

            sc.nextLine();
            
            String pw = sc.nextLine();

            if(pw.equals(found.getPassword())){
                System.out.println("Welcome "+found.getName());
                return found;

            }else{
                System.out.println("Wrong password.");
                return null;
            }
            
        }else{
            System.out.println("Wrong id.");
            return null;
        }
    }

    public void createAccount(Customer c){
       if (accountIDs.size() >= 1000) {
        System.out.println("All IDs (1-1000) are already used!");
        return;
        }

    
        int attempts = 0;

        do {
        accountID = (int) (Math.random() * 1000) + 1;
        attempts++;
        if (attempts > 5000) { 
            System.out.println("Could not generate unique ID, try again later.");
            return;
            }
        } while (accountIDs.contains(accountID));
        
        accountIDs.add(accountID);
        
        c.createAccount(accountID);
        System.out.println("Account created with id: "+accountID);
        
       
        }
    
   
    
    
    public void showAccs(Customer c){

        for(Account a :c.getAccounts()){
            System.out.println("Account no: "+a.accountID+"\nBalance: "+a.balance+"\n-----------------------");
        }
    }

    public void deposit(Customer c){
        showAccs(c);
        System.out.println("Choose the account with it's ID:");
        do{
            accountID = sc.nextInt();
            if(c.getAccountById(accountID)==null){
                System.out.println("Enter a valid account id:");
            }else{
                System.out.println("Enter the amount you want to deposit:");
                double amount = sc.nextDouble();
                c.getAccountById(accountID).deposit(amount);
            }
        }while(c.getAccountById(accountID)==null);

    }
    
    public void withdraw(Customer c){
        showAccs(c);
        System.out.println("Choose the account with it's number:");
        do{
            accountID = sc.nextInt();
            if(c.getAccountById(accountID)== null){
                System.out.println("Enter a valid account id:");
            }
        }while(c.getAccountById(accountID) == null);

        System.out.println("Enter the amount you want to withdraw:");
        double amount = sc.nextDouble();
        if(c.getAccountById(accountID).withdraw(amount) == true){
            System.out.println("You withdrawed "+amount+"\nNew balance is: "+c.getAccountById(accountID).getBalance());
        }else{
            System.out.println("You don't have enough money.");
        }

        
        
        
            

        

    }

    public void transfer(Customer c){
        showAccs(c);
        System.out.println("Enter the id of the account you want to transfer from:");
        do{
            accountID = sc.nextInt();
            if(c.getAccountById(accountID) == null){
                System.out.println("Enter a valid id:");
            }

        }while(c.getAccountById(accountID) == null);

        System.out.println("Enter the id of the acocount you want to transfer to:");
        do{
            accountID2 = sc.nextInt();
            if(c.getAccountById(accountID2) == null){
                System.out.println("Enter a valid id:");
            }

        }while(c.getAccountById(accountID2) == null);

        System.out.println("Enter the amount you want to transfer:");
        double amount = sc.nextDouble();

        if(c.getAccountById(accountID).withdraw(amount) == true){
            
            c.getAccountById(accountID2).deposit(amount);
            System.out.println("Transfer is succesful.");
            
        
        }else{
            System.out.println("You don't have enough money at the account you want to transfer from.");
           

        }

        
    }
        

           
    public void deleteAccount(Customer c){
        showAccs(c);
        System.out.println("Enter the id of the account you want to delete:");
         do{
            accountID = sc.nextInt();
            if(c.getAccountById(accountID) == null){
                System.out.println("Enter a valid id:");
            }

        }while(c.getAccountById(accountID) == null);

        System.out.println("Are you sure, this can not be undone.\nPress y to confirm, press n to stop deleting:");
        int choice = sc.nextInt();
        
        if(c.deleteAccount(choice, c.getAccountById(accountID)) == true ){
            System.out.println("Account has been deleted.");
            accountIDs.remove(accountID);
        }else if(c.deleteAccount(choice, c.getAccountById(accountID)) == false){
            System.out.println("Operation failed.");
        }
        
    }
}

    
    
    
         
    


