public class BankAccountTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("This account is not a bank account");
        }
        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.DEBIT) {
            throw new BankTransactionException("Deposit is allowed only for DEBIT accounts");
        }

        bankAccount.setBalance(bankAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("This account is not a bank account");
        }
        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Withdraw is allowed only for CREDIT accounts");
        }
        if (bankAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on account " + bankAccount.getAccountNumber());
        }

        bankAccount.setBalance(bankAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(fromAccount instanceof BankAccount) || !(toAccount instanceof BankAccount)) {
            throw new BankTransactionException("Both accounts must be bank accounts");
        }
        BankAccount from = (BankAccount) fromAccount;
        BankAccount to = (BankAccount) toAccount;

        if (from.getBankAccountType() != BankAccountType.DEBIT || to.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Transfer is allowed only from DEBIT to CREDIT account");
        }
        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on account " + from.getAccountNumber());
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("This account is not a bank account");
        }
        return account.getBalance();
    }
}
