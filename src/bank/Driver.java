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
			
	public static void main(String[] args) {
		String input = "";
		Scanner scanner = new Scanner(System.in);
		
		Bank bank = new Bank();
		double cash = 1000;
		boolean exit = false;
		
		while (!exit) {
			try {
				System.out.println("Welcome to the bank! How can we help you?\n"
						+ "[1] Open new account\n"
						+ "[2] Access existing account\n"
						+ "[3] Exit");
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
					int pin = 0000;
					boolean pinInvalid = false;
					do {
						try {
							System.out.print(": ");
							pin = Integer.parseInt(scanner.nextLine());
							pinInvalid = false; // If no exception, this line is reached
						} catch (NumberFormatException e) {
							System.out.println("Please input an integer.");
							pinInvalid = true;
						}
					} while (pinInvalid);
					
					// Check if balance input is a double
					System.out.println("Enter your starting balance.");
					double balance = 0.00;
					boolean balanceInvalid = false;
					do {
						try {
							System.out.print(": ");
							balance = Double.parseDouble(scanner.nextLine());
							balanceInvalid = false; // If no exception, this line is reached
						} catch (NumberFormatException e) {
							System.out.println("Please input a decimal.");
							balanceInvalid = true;
						}
					} while (balanceInvalid);
					
					// 
					System.out.println("Which account would you like to open?\n"
							+ "[4] Checking\n"
							+ "[5] Savings\n"
							+ "[6] Certificate of Deposit?");
					System.out.print(": ");
					input = scanner.nextLine();
					String type = switch (input) {
						case "4" -> "checking";
						case "5" -> "savings";
						case "6" -> "cd";
						default -> "";
					};
					bank.makeAccount(name, pin, balance, type);
					
					System.out.println("Thank you. Use your PIN to access your new account.\n");
					break;
				case "2": // INPUT: Access existing account
					break;
				case "3": // INPUT: Exit
					System.out.println("Thank you. Goodbye.\n");
					exit = true;
					break;
				default: // INPUT: Invalid
					System.out.println("Try again.\n");
					break;
				}
			} catch (IllegalArgumentException e) {
				System.out.println("\n" + e + "\n");
			}
		}
		
		scanner.close();
	}
}
