package bankaccountverify;

 class bankAccount {
    protected int accountnumber;
    protected String accountHolderName;
    protected int balance;

    public bankAccount(int accountnumber, String accountHolderName, int balance) {
        this.accountnumber = accountnumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public void displayAccountDetails() {
        System.out.println("Account number is : " + accountnumber);
        System.out.println("Account Holder is : " + accountHolderName);
        System.out.println("Balance : " + balance);
    }

    public void calculateInterest() {
        System.out.println("Calculating Interest....");
    }
}