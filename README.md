# Java Bank
This project creates a basic interaction between a user and a bank through the terminal. With this project, you can navigate the simplified experience of visiting a bank by creating different types of accounts, depositing and withdrawing money, and passing time to see your money grow with interest.

### Original Proposal
*For my final project, I want to create a bank system that allows you to open multiple accounts, deposit and withdraw money, and pass time to see your money grow. The account class structure would begin with an Account superclass and an Account interface, branching into two subclasses: Checking Account and Savings Account. The Savings Account class would have a Certificate of Deposit subclass, and every account would share the ability to deposit, withdraw, and check balance. When creating an account, information such as your name, address, and social security number would be saved to a text file which would allow you to access it later. In addition, the user will be able to deposit money using cash, a card, or a check. Finally, savings accounts would earn interest over time and the user would be able to pass time over days and months to see their money change. Passing time would also allow the user to withdraw money multiple times since savings accounts have different limits on the number of withdrawals and the amount of money withdrawn each day.*

## Compilation Instructions
*Compile and run `Driver.java` to utilize all of the features included in the class.*

When testing the file input/output function for depositing a check:
  1. Create an account with the name `Isaiah`.
  2. Input `check.txt` when prompted after selecting `Y` to deposit a check.
> The class is designed to throw an exception when the name of the check doesn't match the name of the account holder.

## Classes
- `Bank` The main class. Bank objects are used to create, access, and store Account classes, as well as pass time for all accounts in their ArrayLists simultaneously.
- `AccountInterface` The interface for the Account class. This ensures each class extending Account has all deposit, withdraw, and appropriate getter/setter methods to work with the `Bank` class.
- `Account` The parent class for `CheckingAccount`, `SavingsAccount` and `CertificateOfDeposit` classes. This extends the deposit and withdraw methods to every account type and allows every account type to be stored in the same ArrayList. It also has a `toString` method that is used in each subclass and modified slightly.
- `CheckingAccount` The first subclass of `Account`. This class gives the user an account with no withdrawal fees.
- `SavingsAccount` The second subclass of `Account`. This class gives the user an account with an interest rate, withdrawal fee, and monthly withdrawal limits. It is used to demonstrate how the `passTime` method can affect your balance.
- `CertificateOfDeposit` The `SavingsAccount` subclass. This class gives the user a `SavingsAccount` with a higher interest rate but fewer withdrawals through a term length that prevents the user from interacting with the account until a certain amount of time passes.

## Features
- `Open new account` The user can create a new account by inputting their name, PIN, initial balance, and which type of account they want to open.
- `Access existing account` The user can withdraw, deposit, or see the balance of an account they've already created.
- `Withdraw` The user can take a maximum amount of money from an account, depending on the type of account and whether there are withdrawal fees or limits.
- `Deposit cash` The user can deposit a specific amount of money into an account within $20 and $1000.
- `Deposit check` The user can input the path to a text file which includes the first two lines as the name of the account holder and the deposit amount respectively.
- `See balance` The user can see the amount of money currently in the selected account
- `Pass time` The user can 'pass time', simulating a basic representation of growth over time from interest rates on `SavingsAccount` classes.

# Challenges

### What I faced
One of the hardest parts about this project was handling a wide range of inputs from the user. Because my project relied heavily on user interface and input from the user, I felt inclined to use a lot of tools like `do-while` to receive input before checking validity and `Exceptions` to prevent the program from crashing.

Another challenge I faced involved developing the `passTime()` feature because different account types handled time differently. For example, the `SavingsAccount` class only required the amount of time passing in months, since the interest rate was monthly for simplicity. However, the `CertificateOfDeposit` class needed to know if the number of months passed was equal to the term length. If so, the user would be able to withdraw money again. 

This was difficult to check since I wanted to overwrite the existing withdraw method from the `SavingsAccount` parent class but they had different purposes. I also didn't want the user to be notified that they were able to withdraw if they never tried to withdraw in the first place. 

Although these are minor issues, it was equally interested and puzzling to navigate these logical errors. Initially, I wanted to include days, months, and years into the `passTime()` feature but I struggled to grasp the code structure during my test plan, so I simplified the concept by only using the number of months.

```java
public void passTime(int months) {
  int currentWithdrawals = getWithdrawals();
  super.passTime(months);
  // Set time in intervals of the term length to accurately track valid withdrawals
  setTime(getTime() % termLength);
  if (months >= termLength) {
    // Withdrawals automatically reset to 0 here in SavingsAccount passTime() method
    System.out.println("Your CD term has renewed. You can withdraw money.");
  } else {
    setWithdrawals(currentWithdrawals);
  }
}
```

### What I learned
I learned how to handle `InputMismatchException`s better in Java by using `Integer.parseInt()` and `Double.parseDouble` over `Scanner.nextInt()` and `Scanner.nextDouble()`. After some research, I discovered that scanning for integers and doubles leaves a `\n` character behind after the input. When scanning for a string using `Scanner.nextLine()` afterwards, the `\n` is picked up by the scanner, resulting in the user's input being skipped. 

This bug wasn't tricky to spot since I've encountered it before, but my previous solution was to add another `Scanner.nextLine()` statement. However, when developing in a large loop, it became tedious, clunky, and difficult to keep track of. I like this solution because it allows me to specifically handle `NumberFormatExceptions` if `Integer` or `Double` wrapper classes are unable to parse a string.

```java
public static int inputValidInt(Scanner scanner) {
  boolean inputInvalid = false;
  int num = 0;
  do {
    try {
      System.out.print(": ");
      // Alternative to scanner.nextInt()
      num = Integer.parseInt(scanner.nextLine()); // NumberFormatException is called here
      inputInvalid = false;
    } catch (NumberFormatException e) {
      System.out.println("Please input an integer.");
      inputInvalid = true;
    }
  } while (inputInvalid);
  return num;
}
```

# Debugging Summary

### Bugs I encountered and how I fixed them
I encountered a lot of bugs in the `Driver.java` demo when creating helper methods to handle user input. One of them involved using a `do-while` loop to check that the PIN was 4 digits when creating a new account. The bug resulted in the code running infinitely as each subsequent `scanner.nextInt()` was being filled with the previous input. I fixed this issue by using `Integer.parseInt(scanner.nextLine())` because it removed the hidden `\n` in the original scanner call.

I also encountered a bug with the file input/output for depositing a check using a text file. When creating my own text file for testing, I found that comparing the first line of the file to the name of the account holder would actually compare the file name. For example, the comparison was between `"Isaiah"` and `check.txt`. 

```java
// Account.java
Scabber checkReader = new Scanner(new File(file));
String name = checkReader.nextLine();
if (!name.equalsIgnoreCase(getName())) {
  System.out.println("Check owner does not match account holder.");
  return false;
}
```

Ultimately, I refactored the entire method using the code from the CMSC133 Photo Manager project as reference which resolved the issue. Some differences between my original code and the Photo Manager code were that I was using `FileNotFoundException` instead of `IOException` and looping through the file with `.nextLine()` rather than `.next()`.

### Tools and techniques I used
The most useful tool for debugging I used was print debugging, which allowed me to keep track of the flow of data as my code was running. This especially helped me determine what data was being passed from input to the classes. In reference to the previous bugs, I used print debugging to determine why my check deposit method wasn't working since I printed the name from the text file and the name from the account to notice their difference.

# Test Plan
The following tests can be found in `src/bank/PublicTests.java` and `src/bank/ReleaseTests.java`.

### Public Tests
- `createAccounts()` This test is meant to identify whether the `Bank` and `Account` constructors assign the parameters properly and the `toString()`s display the parameters in a formatted way.
- `depositAndWithdraw()` This test allows the user to deposit and withdraw different amounts of money from the same account to see if the balance is changed properly. It also tests the withdrawal fee function.
- `passTime()` This test shows whether the balance of a `SavingsAccount` object changes when time passes based on the number of months between the current date and the date the object was created.

### Release Tests
- `depositCheck()` This test ensures that the `deposit` method works when a text file is inputted rather than the direct value. It requires the text file to include the name of the account holder and the amount of money being deposited.
- `withdrawCD()` This test specifically checks if the `CertificateOfDeposit` class implements withdrawal fees and withdrawal limits correctly based on the `passTime()` method. `CertificateOfDeposit` uniquely handles the `timeOpened` parameter compared to the other classes.
- `withdrawalFee()` This test compares the withdrawal fees of `CheckingAccount`, `SavingsAccount`, and `CertificateOfDeposit` by creating objects with the same balance and displaying each balance after withdrawal.
