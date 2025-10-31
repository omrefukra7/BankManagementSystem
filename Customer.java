
import java.util.ArrayList;
import java.util.Scanner;

public class Customer {
    private String name;
    private int customerID;
    private String password;
    private ArrayList<Account> accounts;
    private ArrayList<Integer> ownedaccIDs;
    private int accountID;
    
    

    private Scanner sc = new Scanner(System.in);

    public Customer(String name, int customerID,String password){

        this.name = name;
        this.password = password;
        this.customerID = customerID;
        this.accounts = new ArrayList<>();
        this.ownedaccIDs = new ArrayList<>();
    }

    public void createAccount(int accountID){
        Account a = new Account(accountID);
        ownedaccIDs.add(accountID);
        accounts.add(a);
        

        
    }

    public Account getAccountById(int id){
        for(Account a : accounts){
            if(id == a.accountID){
                return a;
            }
        }
        return null;    
        
    }

    public String getPassword(){
        return this.password;
    }

    public ArrayList<Account> getAccounts(){

        return this.accounts;
    }

    public int getID(){

        return this.customerID;
    }

    public String getName(){

        return this.name;
    }

    
    
    public boolean deleteAccount(int choice,Account a){
        if(choice == 1){
            ownedaccIDs.remove(a.accountID);
            accounts.remove(a);

            
            System.gc();
            
            return true;
            

        }else{
        
            return false;
        }

   }
}
