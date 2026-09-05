package Interface.Payments.Bankaccount;

interface Bank{
    public String BANK_NAME = "ABC Bank";
   public int INTEREST_RATE = 5;

}
class SavingsAccount implements Bank{
  public void displayBankDetails(){
      System.out.println("Bank name : " +BANK_NAME);
      System.out.println("Interest rate : " +INTEREST_RATE);
  }
}
public class Main {
    public static void main(String[] args) {


    SavingsAccount savingsAccount = new SavingsAccount();
    savingsAccount.displayBankDetails();


}
}