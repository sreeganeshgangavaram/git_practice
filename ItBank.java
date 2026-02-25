interface BankAccount{
  void deposit(int amount);
  void withdraw(int amount);
}
class SavingsAccount implements BankAccount{
  double interestrate;
  int accountnumber;
  double balance;
  SavingsAccount(int accountnumber,double balance,double interestrate){
    this.accountnumber=accountnumber;
    this.balance=balance;
    this.interestrate=interestrate;
  }
  public void deposit(int amount  ){
    if(balance>=1000){
      if(amount>0){
          balance=balance+amount;
          System.out.println("Successfully deposited "+amount+"to your Savings account!!\nCurrent balance is: "+balance);
        }
        else
          System.out.println("Invalid amount entered!!");
      }
    else
      System.out.println("You need to maintain a minimum balance of Rs:1000 in your Savings account!!");
    }
  public void withdraw(int  amount){
    if(balance>=1000){
      if(amount<=0||amount>balance){
        System.out.println("Invalid amount entered!!");
      }
      else{
        balance=balance-amount;
        System.out.println("Successfully withdrawn :"+amount+"from your current account!!\nCurrent balance is: "+balance);
      }
    }
    else
      System.out.println("You need to maintain a minimum balance of Rs:1000 in your Savings account!!");  
  }   
  public void interest(){
    double interestamount=balance*interestrate/100;
    System.out.println("Your interest amount is:"+interestamount);
  }

}
class CurrentAccount implements BankAccount{
  double overdraftlimit;
  int accountnumber;
  double balance;
  CurrentAccount(int accountnumber,double balance,double overdraftlimit){
    this.accountnumber=accountnumber;
    this.balance=balance;
    this.overdraftlimit=overdraftlimit;
  }
  public void deposit(int amount){
    if(amount>0){
        balance=balance+amount;
        System.out.println("Successfully deposited"+amount+"to your Current account!!\nCurrent balance is: "+balance);
      }
      else
        System.out.println("Invalid amount entered!!");
  }
  public void withdraw(int  amount){
    if((amount <= balance + overdraftlimit)&&amount>=0){
      balance -= amount;
      System.out.println("Successfully withdrawn "+amount+"from your Current account!!\nCurrent balance is: "+balance);
    }
    else
      System.out.println("Overdraft limit exceeded");
  }
}
public class ItBank{
  public static void main(String args[]){
    SavingsAccount a=new SavingsAccount(1,20000.0,7.5);
    a.deposit(20);
    CurrentAccount c=new CurrentAccount(2,1000000.0,200000);
    c.withdraw(12000);
  }
}
