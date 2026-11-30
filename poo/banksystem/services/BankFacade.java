package poo.banksystem.services;

import poo.banksystem.entities.Account;

public class BankFacade {

    // === SINGLETON ===
    private static BankFacade instance;

    private BankFacade() {
        this.operationProcess = new OperationProcess();
    }

    public static BankFacade getInstance() {
        if (instance == null) {
            instance = new BankFacade();
        }
        return instance;
    }

    private Account account;
    private OperationProcess operationProcess;

    public void createAccount(String customerName) {
        this.account = new Account(customerName, 0.0);
    }

    public void deposit(double amount) {
        operationProcess.setOperationProcess(new Deposit());
        operationProcess.process(amount, account);
    }

    public void withdraw(double amount) {
        operationProcess.setOperationProcess(new Withdrawal());
        operationProcess.process(amount, account);
    }

    public void loan(double amount) {
        operationProcess.setOperationProcess(new Loan());
        operationProcess.process(amount, account);
    }

    public void printHistory() {
        account.printHistory();
    }

    public double getBalance() {
        return account.getBalance();
    }
    
    public String getAccountName() {
        return account.getName();
    }

}