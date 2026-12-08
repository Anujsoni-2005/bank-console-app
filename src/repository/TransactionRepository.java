package repository;

import domain.Transaction;

import java.util.*;

public class TransactionRepository {
    private final Map<String, List<Transaction>> txByAccount= new HashMap<>();
    public void add(Transaction transaction) {
        if(txByAccount.containsKey(transaction.getAccountNumber())) {
            txByAccount.get(transaction.getAccountNumber()).add(transaction);
        }else{
            List<Transaction> list = new ArrayList<>();
            list.add(transaction);
            txByAccount.put(transaction.getAccountNumber(), list);
        }
//        List<Transaction> list = txByAccount.computeIfAbsent(transaction.getAccountNumber(),
//                k -> new ArrayList<>());
//        list.add(transaction);
    }

    public List<Transaction> findByAccount(String account) {
        return new ArrayList<>(txByAccount.get(account));
    }
}
