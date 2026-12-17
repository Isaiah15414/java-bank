package bank;

import java.util.Scanner;

public class Driver {	
	public static boolean hasDigits(String s) {
		for (char c : s.toCharArray()) {
			if (Character.isDigit(c)) {
				return true;
			}
		}
		return false;
	}
	
	public static String chooseAccount(String string) {
		return switch (string) {
			case "4" -> "checking";
			case "5" -> "savings";
			case "6" -> "cd";
			default -> "";
		};
	}
	
	public static int inputValidInt(Scanner scanner) {
		boolean inputInvalid = false;
		int num = 0;
		do {
			try {
				System.out.print(": ");
				num = Integer.parseInt(scanner.nextLine());
				inputInvalid = false;
			} catch (NumberFormatException e) {
				System.out.println("Please input an integer.");
				inputInvalid = true;
			}
		} while (inputInvalid);
		return num;
	}

	public static double inputValidDouble(Scanner scanner) {
		boolean inputInvalid = false;
		double num = 0;
		do {
			try {
				System.out.print(": ");
				num = Double.parseDouble(scanner.nextLine());
				inputInvalid = false;
			} catch (NumberFormatException e) {
				System.out.println("Please input a decimal.");
				inputInvalid = true;
			}
		} while (inputInvalid);
		return num;
	}
			
	public static void main(String[] args) {
		String input = "";
		Scanner scanner = new Scanner(System.in);
		boolean inputInvalid;
		
		Bank bank = new Bank();
		boolean exit = false;
		
		while (!exit) {
			try {
				System.out.println("Welcome to the bank! How can we help you?\n"
						+ "[1] Open new account\n"
						+ "[2] Access existing account\n"
						+ "[3] Pass time");
				System.out.print(": ");
				input = scanner.nextLine();	
				System.out.println();
				switch (input) {
				
				case "1": // INPUT: Open new account
					
					// Check if the name only contains alphabetic characters
					System.out.println("Enter your name.");
					String name = "";
					do {
						System.out.print(": ");
						name = scanner.nextLine();
					} while (hasDigits(name) || name.isBlank());
					
					// Check if pin input is an integer
					System.out.println("Enter your 4-digit PIN number.");
					int newPin = inputValidInt(scanner);
					
					// Check if balance input is a double
					System.out.println("Enter your starting balance.");
					double startingBalance = inputValidDouble(scanner);
					
					// Check if account type is valid
					System.out.println("Which account would you like to open?\n"
							+ "[4] Checking\n"
							+ "[5] Savings\n"
							+ "[6] Certificate of Deposit");
					System.out.print(": ");
					input = scanner.nextLine();
					if (input.equals("")) {
						System.out.println("Returning to menu...\n");
						break;
					}
					bank.makeAccount(name, newPin, startingBalance, chooseAccount(input));
					System.out.println("Thank you. Use your PIN to access your new account.\n");
					break;
				
				case "2": // INPUT: Access existing account
					
					// Check if pin input is an integer
					System.out.println("Enter your 4-digit PIN number.");
					int pin = inputValidInt(scanner);
					
					// Select account type
					Account activeAccount;
					System.out.println("Which account would you like to access?\n"
							+ "[4] Checking\n"
							+ "[5] Savings\n"
							+ "[6] Certificate of Deposit");
					System.out.print(": ");
					input = scanner.nextLine();
					if (input.equals("")) {
						System.out.println("Returning to menu...\n");
						break;
					}
					
					// Check account validity
					activeAccount = bank.getAccount(pin, chooseAccount(input));
					if (activeAccount == null) {
						System.out.println("Account not found. Returning to menu...\n");
						break;
					}
					
					// Withdraw or deposit money
					System.out.println("Hello '" + activeAccount.getName() + "'! What would you like to do?\n"
							+ "[7] Withdraw\n"
							+ "[8] Deposit\n"
							+ "[9] See balance");
					System.out.print(": ");
					input = scanner.nextLine();
					if (input.equals("7")) {
						double withdrawal;
						do  {
							System.out.println("How much money would you like to withdraw?");
							withdrawal = inputValidDouble(scanner);
						}
						while (!activeAccount.withdraw(withdrawal));
						System.out.println("Your account has $" + activeAccount.getBalance() + " remaining.");
					} else if (input.equals("8")) {
						System.out.print("Would you like to deposit a check? [y/N]\n: ");
						input = scanner.nextLine();
						if (input.equals("y")) {
							System.out.println("Enter the check file path. (try 'check.txt')\n: ");
							input = scanner.nextLine();
							if (activeAccount.deposit(input)) {
								System.out.println("Your account now has $" + activeAccount.getBalance() + ".");
							} else {
								System.out.println("Returning to menu...\n");
								break;
							}
						} else {
							System.out.println("Skipping check deposit...");
							double deposit;
							do {
								System.out.println("How much money would you like to deposit?");
								deposit = inputValidDouble(scanner);
							}
							while (!activeAccount.deposit(deposit));
							System.out.println("Your account now has $" + activeAccount.getBalance() + ".");
						}
					} else if (input.equals("9")) {
						System.out.println("Your account has $" + activeAccount.getBalance() + " total.");
					} else {
						System.out.println("Returning to menu...\n");
						break;
					}
					
					System.out.println("Thank you. Returning to menu...\n");
					break;
				
				case "3": // INPUT: Pass time
					System.out.print("How many months do you want to pass?\n");
					int months = inputValidInt(scanner);
					bank.passTime(months);
					System.out.println("Thank you. Returning to menu...\n");
					break;
				
				default: // INPUT: Invalid
					System.out.println("Thank you for using the bank.\n");
					exit = true;
					break;
				}
			} catch (IllegalArgumentException e) {
				System.out.println("\n" + e + "\n");
			}
		}
		
		System.out.println(bank);
		scanner.close();
	}
}
