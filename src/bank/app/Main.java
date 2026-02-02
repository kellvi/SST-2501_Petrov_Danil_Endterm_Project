package bank.app;

import bank.domain.Client;
import bank.exception.BankException;
import bank.repository.impl.*;
import bank.service.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ClientRepositoryImpl clientRepo = new ClientRepositoryImpl();
        AccountRepositoryImpl accountRepo = new AccountRepositoryImpl();

        BankService bankService = new BankService(clientRepo, accountRepo);
        AccountService accountService = new AccountService(accountRepo);

        try {
            System.out.print("Введите имя клиента: ");
            String name = scanner.nextLine();

            Client client = new Client(1, name);
            bankService.createClient(client);

            System.out.print("Тип счета (savings / checking): ");
            String type = scanner.nextLine();

            bankService.openAccount(client, type, 1001);

            System.out.print("Введите сумму пополнения: ");
            double deposit = scanner.nextDouble();
            accountService.deposit(1001, deposit);

            System.out.print("Введите сумму снятия: ");
            double withdraw = scanner.nextDouble();
            accountService.withdraw(1001, withdraw);

            accountService.applyInterest(1001);

            System.out.println("Текущий баланс: " +
                    accountService.getBalance(1001));

        } catch (BankException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
