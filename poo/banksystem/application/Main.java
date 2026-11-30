package poo.banksystem.application;

import poo.banksystem.services.BankFacade;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankFacade bank = BankFacade.getInstance();

        System.out.print("Customer name: ");
        bank.createAccount(sc.nextLine());

        while (true) {
            System.out.printf("%nBalance: $%.2f%n", bank.getBalance());
            System.out.println("1 - Withdrawal | 2 - Deposit | 3 - Loan | 4 - History | 'exit'");
            String in = sc.nextLine();

            if (in.equals("exit")) break;

            int op = Integer.parseInt(in);

            if (op == 4) {
                bank.printHistory();
                continue;
            }

            System.out.print("Amount: $ ");
            double amount = sc.nextDouble();
            sc.nextLine();

            switch (op) {
                case 1 -> bank.withdraw(amount);
                case 2 -> bank.deposit(amount);
                case 3 -> bank.loan(amount);
            }
        }
    }
}