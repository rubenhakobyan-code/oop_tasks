public class CardTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("This account is not a card");
        }
        CardAccount card = (CardAccount) account;

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card " + card.getAccountNumber() + " is blocked");
        }

        card.setBalance(card.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("This account is not a card");
        }
        CardAccount card = (CardAccount) account;

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card " + card.getAccountNumber() + " is blocked");
        }
        if (card.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on card " + card.getAccountNumber());
        }

        card.setBalance(card.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(fromAccount instanceof CardAccount) || !(toAccount instanceof CardAccount)) {
            throw new BankTransactionException("Both accounts must be cards");
        }
        CardAccount fromCard = (CardAccount) fromAccount;
        CardAccount toCard = (CardAccount) toAccount;

        if (fromCard.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card " + fromCard.getAccountNumber() + " is blocked");
        }
        if (toCard.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card " + toCard.getAccountNumber() + " is blocked");
        }
        if (fromCard.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on card " + fromCard.getAccountNumber());
        }

        fromCard.setBalance(fromCard.getBalance() - amount);
        toCard.setBalance(toCard.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("This account is not a card");
        }
        return account.getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        cardAccount.setCardStatus(CardStatus.BLOCKED);
    }
}
