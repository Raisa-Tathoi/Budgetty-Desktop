# My Personal Project - Budget Tracking Pet

# General Project Description

- What will the application do?
Gamified budget tracker of the month

Input: 
Income 
Expenses (drop down to pick on what)

Output: screen divided in three -- add income/expense; graphics showing two things: a bar graph comparing money in & money out, a pie chart showing what category expenses are going into, and a pet/plant whose health/happiness/prosperity depends on how the (income-expense) is going, can feed pet at any state: however, depending on if ur savings is in neg u give it rotten (then it throws up) or good food.

- Who will use it?
Students, people who need to visualize their expenses better


- Why is this project of interest to you?
At the end of every month, my friends and I always ended up asking the question "Where is our money going? Why is it empty?"  
Now there are a lot of budget trackers online, but we wanted to be able to visualize the state of our finances in a more fun way. 
Like a pet whose state depended on our month savings!!


## User Stories
- As a user, I want to be able to add an income to a list of incomes with specific month
- As a user, I want to be able to add an expense to a list of expenses, specify the category of the expense and month
- As a user, I want to be able to view my total income/expense for a specific month
- As a user, I want to be able to view my full list of incomes/expenses
- As a user, I want to be able to view a pie chart of the categories of my expenses and a list of my expenses for the month.
- As a user, I want to be able to have a bar graph visualizating my total income vs total expense for the month.
- As a user, I want to have a screen pet whose well-being reflects my savings for the month.
- As a user, I want to be able to feed my pet food to increase it's well-being 
- As a user, I want to have the option to save my progress & quit or just quit my application in the main menu
- As a user, I want to have the option to load my previous progress when I start the application

## Instructions for End User
- You can view the panel that displays the Xs that have already been added to the Y by clicking on the Income/Expense button on Main page
- You can "add X to a Y" by going to IncomeFrame and then clicking on "Add Income" in the top of the left panel in Income Frame. Same for expense
- You can filter by category for Expense by clicking on filter drop down at top of Expense frame and selecting category.
- Month for income but clicking on the filter drop down at the top of the Income frame and selecting month. 
- You can locate my visual component by going to Income frame and adding an income or going to Expense frame and adding expense. You can also go to Pet frame to see Pet health bar and pet mood change when bar is positive.
- You can save the state of my application by clicking on "Save and Quit" in main menu.
- You can reload the state of my application by selecting "Yes" on the pop up when you first try to run the application.
- Be sure to click the refreshHealth button in Pet when balance changes.


## Phase 4: Task 2
Sun Mar 29 15:43:08 PDT 2026
Income added: May | $200
Sun Mar 29 15:43:28 PDT 2026
Expense added: May | $300
Sun Mar 29 15:43:34 PDT 2026
Pet fed!
Sun Mar 29 15:43:41 PDT 2026
Pet fed!

Could not add logs for filtering because the filter function works by filtering the table and calling built in javax.swing functions instead of calling methods from the model package.

## Phase 4: Task 3
I would introduce an abstract class that both Incomes and Expenses would extend. Currently, these two classes share a very simlar outline: both have a list of items, implement Writable, and both implement add(), toJSon() & total(). I would extract the shared behaviour into the parent class to reduce code duplication and make the design easier to maintain. The same refactoring would be applied to Income and Expense themselves (since they share the same fields along with getters, setters and toJson() logic). The subclasses could implement any aditional class specific methods like category filtering. I would also explicitly add filtering methods to the model classes such as filterMonth() on INcomes and Expenses. But right now Im relying on Java's built-in TableRowSorter and regex filters in the GUI. Moving filtering into model would keep the UI code more basic, make filtering easier to test and log. 

My second factoring would be in the UI layer. IncomeFrame and ExpenseFrame are currently separate JFrame windows but I would like to redesign them as JPanel subclasses so that they are in the BudgetFrame. This would give the project a more cohesive single-window layout rather than having multiple floating windows. I would also mirror the abstraction from model package into the GUI for IncomePanel and ExpensePanel since they have a lot of the same structure, buttons and behaviour for adding & viewing.