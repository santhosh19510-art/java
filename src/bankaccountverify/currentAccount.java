package bankaccountverify;

public class currentAccount extends bankAccount {
    public currentAccount(int accountnumber, String accountHolderName, int balance){
        super(accountnumber,
                accountHolderName, balance);
    }
    @Override
    public void calculateInterest() {
        int interest = 0;
        System.out.println("Current has no interest");
    }
}