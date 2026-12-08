package app;

import service.BankService;
import service.impl.BankServicempl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("HELLO AND WELCOME TO BANK CONSOLE");
        boolean running = true;
        BankService bankService= new BankServicempl();
        while(running){
            System.out.println("""
                1) NEW ACCOUNT
                2) DEPOSIT
                3) WITHDRAW
                4) TRANSFER
                5) ACCOUNT STATEMENT
                6) LIST ACCOUNTS
                7) SEARCH ACCOUNTS BY CUSTOMER NAME
                8) EXIT
                """);
            System.out.print("CHOOSE:");
            Scanner sc = new Scanner(System.in);
            String choice =sc.nextLine().trim();
            System.out.println("CHOICE:" + choice);
            switch (choice){
                case "1" -> openAccount(sc,bankService);
                case "2" -> deposit(sc,bankService);
                case "3" -> withdraw(sc,bankService);
                case "4" -> transfer(sc,bankService);
                case "5" -> statement(sc,bankService);
                case "6" -> listAccounts(sc,bankService);
                case "7" -> searchAccounts(sc);
                case "8" -> running =false;
            }
        }


    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.println("customer name");
        String name = sc.nextLine().trim();
        System.out.println("email");
        String email = sc.nextLine().trim();
        System.out.println("Account type (saving / current)");
        String type = sc.nextLine().trim();
        System.out.println("initial deposit");
        String amountStr = sc.nextLine().trim();
        Double initial = Double.valueOf(amountStr);
        String accountNumber = bankService.openAccount(name,email,type);
        if(initial>0){
            bankService.deposit(accountNumber,initial,"deposit");
            System.out.println(accountNumber+" deposited "+initial);
        }


    }

    private static void deposit(Scanner sc,BankService bankService) {
        System.out.println("Account number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount = Double.valueOf(sc.nextLine().trim());
        bankService.deposit(accountNumber,amount,"deposit");
        System.out.println("deposited");
    }

    private static void withdraw(Scanner sc,BankService bankService) {
        System.out.println("Account number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount = Double.valueOf(sc.nextLine().trim());
        bankService.withdraw(accountNumber, amount, "Withdrawal");
        System.out.println("Withdrawn");
    }

    private static void transfer(Scanner scanner, BankService bankService) {
        System.out.println("From Account: ");
        String from = scanner.nextLine().trim();
        System.out.println("To Account: ");
        String to = scanner.nextLine().trim();
        System.out.println("Amount: ");
        Double amount = Double.valueOf(scanner.nextLine().trim());
        bankService.transfer(from, to, amount, "Transfer");
    }

    private static void statement(Scanner sc,BankService bankService) {
        System.out.println("account number: ");
        String account= sc.nextLine().trim();
        bankService.getStatement(account).forEach(a-> System.out.println(a.getAmount()+ "| "+ a.getTimestamp()+"| "+a.getAccountNumber()+"| "+a.getType()));
    }

    private static void listAccounts(Scanner sc, BankService bankService) {
        bankService.listAccounts().forEach(b-> System.out.println(b.getAccountNumber()+" |"+ b.getAccountType()+" |"+ b.getBalance()));
    }

    private static void searchAccounts(Scanner sc) {
        
    }
}
