package ui.console;

// creates the console based ui
// prints total income & total expenses for given month, all income in list, adds income/expense

// update: Currently the UI package takes input for a new income and all;
// Change: when program starts, create a new instance of Pet and asks for which month and name of pet.
// the new instance of pet creates a new instance of incomes and expenses. 
// all new expenses and incomes are added to that instance
// when calculating balance of petHealth, it will be based on that specific month. 
// however the Incomes/Expenses objects in pet
// is allowed to have incomes and expenses for many months but 
// they do not get calculated in balance unless u change the pet month

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Scanner;
import java.util.Set;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

////// a lot of this code is inspired by FlashCardReviewer (lab 4)

@ExcludeFromJacocoGeneratedReport
public class BudgetApp {

    private static final Set<String> MONTHS = Set.of(
            "january", "jan", "february", "feb", "march", "mar", 
            "april", "apr", "may", "june", "jun",
            "july", "jul", "august", "aug",
            "september", "sept", "sep", "october", "oct",
            "november", "nov", "december", "dec"
    );

    private static final String JSON_STORE = "./data/pet.json";

    private Scanner scanner;
    private boolean isProgramRunning;

    private Incomes incomes;
    private Expenses expenses;
    private Pet pet;

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: creates an instance of the BudgetTracker console ui application
    public BudgetApp() {
        init();

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        printDivider();
        System.out.println("Welcome to the Budget Tracking app!");
        printDivider();

        loadProgress();

        while (this.isProgramRunning) {
            handleMenu();
        }
    }

    // EFFECTS: asks user if they wish to load progress, if so, loads progress
    //          otherwise runs customize pet
    public void loadProgress() {

        System.out.println("Would you like to load your progress?");
        System.out.println("Y: Yes");
        System.out.println("N: No");
        System.out.println("Input Y or N: ");

        String answer = this.scanner.nextLine();
        
        if (answer.equalsIgnoreCase("y")) {
            loadPet();
        } else {
            customizePet();
        }

    }

    // MODIFIES: this
    // EFFECTS: initializes the application with the starting values
    public void init() {
        this.pet = new Pet(null, null);
        this.incomes = pet.getIncomes();
        this.expenses = pet.getExpenses();
        this.scanner = new Scanner(System.in);
        this.isProgramRunning = true;
    }

    // EFFECTS: displays and processes inputs for the main menu
    public void handleMenu() {
        displayMainMenu();
        String input = this.scanner.nextLine();
        processMenuCommands(input);
    }

    // MODIFIES: pet
    // EFFECTS: sets pet name and month
    public void customizePet() {

        System.out.println("What would you like to name your money friend?");
        String n = this.scanner.nextLine();
        pet.setName(n);

        System.out.println("\nWhat month is your pet responsible for?");
        String m = this.scanner.nextLine();

        validMonth(m, "\nWhat month is your pet responsible for?");

        pet.setMonth(m);

        System.out.println("\nHello! I am " + n + "!");
        System.out.println("Here to help you track your finances for " + m + "!\n");

    }

    // EFFECTS: displays current balance for pet month and 
    //          a list of sub-menus that can be accessed thru the main menu + quit option
    public void displayMainMenu() {
        System.out.println("\nCurrent Balance for " + pet.getMonth() + ": " + pet.balance() + "\n");

        System.out.println("Please select an option:\n");
        System.out.println("e: Expenses Menu");        
        System.out.println("i: Income Menu");        
        System.out.println("p: Pet Menu");

        System.out.println("s: Save Progress & Quit");

        System.out.println("q: Exit the application (Warning: You will lose your progress)");
        printDivider();
    }

    // EFFECTS: processes the user's input in the main menu
    @SuppressWarnings("methodlength")
    public void processMenuCommands(String input) {
        printDivider();
        switch (input) {

            case "i":
                displayIncomeMenu();
                String in = this.scanner.nextLine();
                processIncomeMenuCommands(in);
                break;

            case "e":
                displayExpenseMenu();
                String inp = this.scanner.nextLine();
                processExpenseMenuCommands(inp);
                break;

            case "p":
                displayPetMenu();
                String i = this.scanner.nextLine();
                processPetMenuCommands(i);
                break;

            case "s":
                savePet();
                quitApplication();
            
            case "q":
                quitApplication();
                break;
            
            default:
                System.out.println("Invalid option inputted. Please try again.");
        }
        printDivider();
    }

    // EFFECTS: saves the pet to file
    private void savePet() {
        try {
            jsonWriter.open();
            jsonWriter.write(pet);
            jsonWriter.close();
            System.out.println("Saved " + pet.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads pet from file
    private void loadPet() {
        try {
            pet = jsonReader.read();
            this.incomes = pet.getIncomes();
            this.expenses = pet.getExpenses();
            System.out.println("Loaded " + pet.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    //EFFECTS: displays income menus
    public void displayIncomeMenu() {
        System.out.println("ai: Add a new income");
        System.out.println("ti: View total income");
        System.out.println("vi: View all incomes");
        System.out.println("b: Back to main menu");
        printDivider();
    }

    //EFFECTS: processes income menu commands
    @SuppressWarnings("methodlength")
    public void processIncomeMenuCommands(String in) {
        printDivider();
        switch (in) {
            case "ai":
                addNewIncome();
                displayIncomeMenu();
                String i = this.scanner.nextLine();                
                processIncomeMenuCommands(i);
                break;
            case "ti":
                viewTotalIncome();
                displayIncomeMenu();
                String inp = this.scanner.nextLine();                
                processIncomeMenuCommands(inp);
                break;
            case "vi":
                viewAllIncomes();
                displayIncomeMenu();
                String input = this.scanner.nextLine();                
                processIncomeMenuCommands(input);
                break;
            case "b":
                displayMainMenu();
                break;
            default:
                System.out.println("Invalid input. Please try again!");
        }
        
    }

    //EFFECTS: displays expense menus
    public void displayExpenseMenu() {
        System.out.println("ae: Add a new expense");
        System.out.println("te: View total expense");
        System.out.println("ve: View all expenses");
        System.out.println("b: Back to main menu");
        printDivider();
    }

    //EFFECTS: processes expense menu commands
    @SuppressWarnings("methodlength")
    public void processExpenseMenuCommands(String inp) {
        printDivider();
        switch (inp) {
            case "ae":
                addNewExpense();
                displayExpenseMenu();
                String i = this.scanner.nextLine();                
                processExpenseMenuCommands(i);
                break;
            case "te":
                viewTotalExpense();
                displayExpenseMenu();
                String in = this.scanner.nextLine();                
                processExpenseMenuCommands(in);
                break;
            case "ve":
                viewAllExpenses();;
                displayExpenseMenu();
                String input = this.scanner.nextLine();                
                processExpenseMenuCommands(input);
                break;
            case "b":
                displayMainMenu();
                break;
            default:
                System.out.println("Invalid input. Please try again!");
        }
    }

    // EFFECTS: displays a list of commands that can be used on pet
    //          display pet, pet name, month and health
    public void displayPetMenu() {
        printPet();
        System.out.println("\nName: " + pet.getName());
        System.out.println("Month: " + pet.getMonth() + "\n");
        System.out.println("Health Score: " + pet.getHealth() + "\n");
        System.out.println("Please select an option:\n");
        System.out.println("n: Edit name");
        System.out.println("m: Edit month");
        System.out.println("f: feed pet");
        System.out.println("b: Back to main menu");
        printDivider();
    }

    // EFFECTS: processes the user's input in the pet menu
    @SuppressWarnings("methodlength")
    public void processPetMenuCommands(String i) {
        
        printDivider();
        switch (i) {
            case "n":
                editPetName();
                displayPetMenu();
                String in = this.scanner.nextLine();                
                processPetMenuCommands(in);
                break;
            case "m":
                editPetMonth();
                displayPetMenu();
                String inp = this.scanner.nextLine();                
                processPetMenuCommands(inp);
                break;
            case "f":
                feedPet();
                displayPetMenu();
                String input = this.scanner.nextLine();                
                processPetMenuCommands(input);
                break;
            case "b":
                displayMainMenu();
                break;
            default:
                System.out.println("Invalid pet input. Please try again!");

        }
    }

    // EFFECTS: calls feed on pet and displays updated health
    public void feedPet() {
        pet.feed();
        System.out.println("I am fed!");
        System.out.println("My new health score: " + pet.getHealth());
    }

    //EFFECTS: edit the month that pet is responsible for
    public void editPetMonth() {

        System.out.println("\nWhat month would you like me to be responsible for?");
        String m = this.scanner.nextLine();

        validMonth(m, "\nWhat month would you like me to be responsible for?");
        
        pet.setMonth(m);
    }

    //EFFECTS: edit pet name
    public void editPetName() {
        System.out.println("\nWhat's my new name?");
        String n = this.scanner.nextLine();
        pet.setName(n);
    }

    // EFFECTS: prints a simplified version of pet image on the console
    public void printPet() {
        System.out.println("     /\\_/\\    ");
        System.out.println("  = (• . •) = ");
        System.out.println("    /     \\    ");
    }

    // MODIFIES: this
    // EFFECTS: adds a new income to the list of incomes
    public void addNewIncome() {
        System.out.println("How much would you like to add:");
        String amount = this.scanner.nextLine();
        int a = Integer.valueOf(amount);

        System.out.println("\nWhat month is this for:");
        String month = this.scanner.nextLine();

        validMonth(month, "\nWhat month is this for:");

        Income income = new Income(a, month);

        this.incomes.add(income);
        System.out.println("\nNew income successfully added!");
    }

    // MODIFIES: this
    // EFFECTS: displays total income
    public void viewTotalIncome() {
        displayTotalIncome(this.incomes);
    }

    // MODIFIES: this
    // EFFECTS: displays total income, but if there is no income prompts u to enter one
    public void displayTotalIncome(Incomes i) {
        if (i.getIncomes().isEmpty()) {
            System.out.println("Error: No incomes this month.");
            return;
        } else {

            System.out.println("Which month's income do you want?");
            String m = this.scanner.nextLine();

            validMonth(m, "\nWhich month's income do you want?");

            System.out.println(this.incomes.totalIncomes(m));
            
        }
    }

    //EFFECTS: prints all incomes on screen if incomes isnt empty
    public void viewAllIncomes() {
        if (incomes.getIncomes().isEmpty()) {
            System.out.println("No incomes recorded.");
            return;
        }
        System.out.println("----- All Incomes -----");
        for (Income i: incomes.getIncomes()) {
            System.out.println(" $" + i.getAmount() + " | " + i.getMonth());
        }

        printDivider();
    }

    // MODIFIES: this
    // EFFECTS: adds a new expense to the list of expenses
    public void addNewExpense() {
        System.out.println("How much did you spend:");
        String amount = this.scanner.nextLine();
        int a = Integer.valueOf(amount);

        System.out.println("\nWhat month is this for:");
        String month = this.scanner.nextLine();

        validMonth(month, "\nWhat month is this for:");
        
        System.out.println("\nOn what did you spend:");
        String category = this.scanner.nextLine();

        Expense expense = new Expense(a, month, category);

        this.expenses.add(expense);
        System.out.println("\nNew expense successfully added!");
    }

    // MODIFIES: this
    // EFFECTS: displays total expense
    public void viewTotalExpense() {
        displayTotalExpense(this.expenses);
    }

    // MODIFIES: this
    // EFFECTS: displays total expense unless expenses is empty
    public void displayTotalExpense(Expenses e) {
        if (e.getExpenses().isEmpty()) {
            System.out.println("Error: No expenses this month.");
            return;
        } else {
            System.out.println("Which month's expense do you want?");
            String m = this.scanner.nextLine();

            validMonth(m, "\nWhich month's expense do you want?");

            System.out.println(this.expenses.totalExpenses(m));
        }
    }    


    //EFFECTS: prints all expenses on screen
    public void viewAllExpenses() {
        if (expenses.getExpenses().isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        System.out.println("----- All Expenses -----");
        for (Expense e: expenses.getExpenses()) {
            System.out.println(" $" + e.getAmount() + " | " + e.getCategory() + " | " + e.getMonth());
        }

        printDivider();
    }

    // MODIFIES: this
    // EFFECTS: prints a closing message and marks the program as not running
    public void quitApplication() {
        System.out.println("Thanks for using the Budget app!");
        System.out.println("Have a good day!");
        this.isProgramRunning = false;
    }

    // EFFECTS: prints out a line of dashes to act as a divider
    private void printDivider() {
        System.out.println("------------------------------------");
    }

    // EFFECTS: checks whether inputted month is in acceptable set
    public void validMonth(String m, String invalidMessage) {

        while (!(MONTHS.contains(m.toLowerCase()))) {
            System.out.println("Invalid Month. Please try again.");

            System.out.println(invalidMessage);
            m = this.scanner.nextLine();
        }
    }
    
}
