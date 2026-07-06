package com.ui;

import java.util.Scanner;

import com.service.ATMService;
import com.service.ATMServiceImpl;

public class ATMConsole {

	private ATMService atmService = new ATMServiceImpl();
	private Scanner scanner = new Scanner(System.in);

	public void start() {

		while (true) {
			System.out.println("\n===== Welcome to SmartBank ATM =====");
			System.out.println("1. Login");
			System.out.println("2. Exit");
			System.out.print("Choose option: ");

			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				handleLogin();
				break;
			case 2:
				System.out.println("Thank you for using SmartBank ATM!");
				System.exit(0);
			default:
				System.out.println("Invalid option!");
			}
		}
	}

	private void handleLogin() {

		System.out.print("Enter Account Number: ");
		long accNo = scanner.nextLong();

		System.out.print("Enter PIN: ");
		int pin = scanner.nextInt();

		if (atmService.login(accNo, pin)) {
			showMenu();
		}
	}

	private void showMenu() {

		while (true) {
			System.out.println("\n===== ATM MENU =====");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Transfer");
			System.out.println("5. Mini Statement");
			System.out.println("6. Change PIN");
			System.out.println("7. Logout");
			System.out.print("Choose option: ");

			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				atmService.checkBalance();
				break;

			case 2:
				System.out.print("Enter amount to deposit: ");
				double depositAmount = scanner.nextDouble();
				atmService.deposit(depositAmount);
				break;

			case 3:
				System.out.print("Enter amount to withdraw: ");
				double withdrawAmount = scanner.nextDouble();
				atmService.withdraw(withdrawAmount);
				break;

			case 4:
				System.out.print("Enter receiver account number: ");
				long receiver = scanner.nextLong();
				System.out.print("Enter amount to transfer: ");
				double transferAmount = scanner.nextDouble();
				atmService.transfer(receiver, transferAmount);
				break;

			case 5:
				atmService.miniStatement();
				break;

			case 6:
				System.out.print("Enter old PIN: ");
				int oldPin = scanner.nextInt();
				System.out.print("Enter new PIN: ");
				int newPin = scanner.nextInt();
				atmService.changePin(oldPin, newPin);
				break;

			case 7:
				atmService.logout();
				return;

			default:
				System.out.println("Invalid option!");
			}
		}
	}
}
