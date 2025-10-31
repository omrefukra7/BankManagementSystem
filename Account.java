

public class Account {
   protected int accountID;
   protected double balance;
   

   public Account(int accountID){
    this.accountID = accountID;
    

   }

   public void  deposit(double amount){
   
    this.balance += amount;
   }

   public boolean withdraw(double amount){
   
    if(amount <= this.balance){
        this.balance -= amount;
        return true;
    }else{
        return false;
    }
   }

   public double getBalance(){

    return this.balance;
   }

   public int getAccountNumber(){

    return this.accountID;
   }

   

   

    
}
