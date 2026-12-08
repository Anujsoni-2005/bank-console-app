package service.impl;

import domain.Account;
import domain.Transaction;
import domain.Type;
import repository.AccountRepository;
import repository.TransactionRepository;
import service.BankService;

import javax.security.auth.login.AccountNotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServicempl implements BankService {
    private final AccountRepository accountRepository = new AccountRepository();
    private final TransactionRepository transactionRepository = new TransactionRepository();

    @Override
    public String openAccount(String name, String email, String accountType) {
        String customerId = UUID.randomUUID().toString();
        //String accountNumber = UUID.randomUUID().toString();
        String accountNumber = getAccountNumber();
        Account a = new Account(accountNumber, accountType, 0.0, customerId);
        accountRepository.save(a);
        return accountNumber;
    }

    private String getAccountNumber() {
        int temp = accountRepository.findAll().size()+1;
        String accountNumber = String.format("AC%06d",temp);
        return accountNumber;
    }
    @Override
    public List<Account> listAccounts(){
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String note) {
        Account account=accountRepository.findByNumber(accountNumber)
                .orElseThrow(()->new RuntimeException("Account number not found"+ accountNumber));
        account.setBalance(account.getBalance()+amount);
        Transaction transaction = new Transaction(account.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.DEPOSIT);
        transactionRepository.add(transaction);


    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
        Account account=accountRepository.findByNumber(accountNumber)
                .orElseThrow(()->new RuntimeException("Account number not found"+ accountNumber));
        if(account.getBalance()-amount<0){
            throw new RuntimeException("insufficient balance");
        }
        account.setBalance(account.getBalance()-amount);
        Transaction transaction = new Transaction(account.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.WITHDRAW);
        transactionRepository.add(transaction);
    }

    @Override
    public void transfer(String fromAcc, String toAcc, Double amount, String note) {
        //validateAmountPositive.validate(amount);
        if (fromAcc.equals(toAcc))
            throw new RuntimeException("same account transaction");
        Account from = accountRepository.findByNumber(fromAcc)
                .orElseThrow(() -> new RuntimeException("Account not found: " + fromAcc));
        Account to = accountRepository.findByNumber(toAcc)
                .orElseThrow(() -> new RuntimeException("Account not found: " + toAcc));
        if (from.getBalance()-(amount) < 0)
            throw new RuntimeException("Insufficient Balance");

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        transactionRepository.add(new Transaction(from.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note,
                LocalDateTime.now(), Type.TRANSFER_OUT));

        transactionRepository.add(new Transaction(to.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note,
                LocalDateTime.now(), Type.TRANSFER_IN));

    }

    @Override
    public List<Transaction> getStatement(String account) {
        return new ArrayList<>(transactionRepository.findByAccount(account).stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList())
        );
    }
}
