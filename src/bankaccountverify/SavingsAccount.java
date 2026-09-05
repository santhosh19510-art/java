package bankaccountverify;

 class SavingsAccount extends bankAccount{
        public SavingsAccount(int accountnumber,
                              String accountHolderName,
                              int balance){
            super( accountnumber,
             accountHolderName, balance);
        }

     @Override
     public void calculateInterest(){
          double interest ;
          interest = balance * 0.05;
          System.out.println("Savings Interest : " +interest);
     }
}