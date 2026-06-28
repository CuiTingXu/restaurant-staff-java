# Project Explanation

## Scenario Description
This program is like a simple restaurant simulation. It has staff such as waiters and chefs who do their jobs. Tables can be free or in use. Customers enter how many guests, and if okay, reserve a table. The waiter takes orders from a menu with loops and choices. The chef gets more experience from orders. At the end, clean the table and show everything. It shows how classes and objects work together basically. We use the In.java class for input instead of direct Scanner to follow requirements.

## Problems Encountered and Solutions
I ran into some issues while making this and fixed them step by step.

1. **Input Error**: If I typed a letter instead of a number for guests, it crashed with InputMismatchException. This was in main when getting guests with In.readInt() from In.java. The In class handles it with try-catch, prints a message, clears input, and returns 0.

   Before: Direct scanner.nextInt();

   After: Use In.readInt() which wraps try { return scanner.nextInt(); } catch (Exception e) { System.out.println("Please enter a number!"); scanner.next(); return 0; }

2. **Null in Array**: When printing the staff array, if a spot is null, it would cause NullPointerException if I tried to call getInfo() on it. In the for loop in main. I added a check if (arr[i] != null) before printing.

   Before: System.out.println(arr[i].getInfo());

   After: if (arr[i] != null) { System.out.println(arr[i].getInfo()); } else { System.out.println("Vacant slot"); }

3. **Bad Choice in Ordering**: If user picks a number not 1-3, it didn't add anything. No crash, but confusing. In the switch for choices, I added default to print "Dish not available!".

   Before: Switch without default.

   After: default: System.out.println("Dish not available!");

These changes helped the program not crash and be nicer to use. Using In.java for input fixed direct Scanner issues.

## Attributes
I picked these attributes for the classes. Kept them basic but helpful.

- **Staff**:
  - name (private String): For the staff's name. Private so it's safe, can't change directly from outside. String because it's text.
  - age (private int): For age. Int works for numbers like 20-50.

- **Waiter**:
  - tableCount (private int): Counts tables served. Int for whole numbers.

- **Chef**:
  - specialty (private String): What food they're good at. String for words.

- **Table**:
  - number (private int): Table ID. Int for easy counting.
  - isUsed (private boolean): If table is taken. Boolean for yes/no.

Private access keeps data protected, only change through methods. That's good for safety.

## Constructors
Constructors make new objects with starting values.

- **Staff**: Takes name (String) and age (int), sets them. So every staff has name and age from the start.
- **Waiter**: Takes name, age, tableCount. Calls super(name, age) for parent's stuff, then sets tableCount. Makes waiter ready with extra info.
- **Chef**: Takes name, age, specialty. Uses super for name and age, sets specialty.
- **Table**: Takes number (int) and isUsed (boolean), sets them. Quick way to make a table.

Constructors ensure objects are set up right away.

## Methods
Methods let objects do things or share info.

- **Staff**:
  - getInfo(): Returns string with name and age. For showing basics.
  - changeAge(int delta): Adds to age. Like getting older.
  - Getters and setters for name and age: To read or change safely.

- **Waiter**:
  - getInfo(): Overrides to add tableCount. Shows more about waiter.
  - changeAge(int delta): Calls super, adds to tableCount if delta positive. Links age to experience.
  - toString(): String like "Waiter[name,age,tableCount]". Easy printing.

- **Chef**:
  - getInfo(): Overrides to include specialty.
  - changeAge(int delta): Just super to update age.
  - toString(): Like waiter's, with specialty.

- **Table**:
  - useTable(): Sets isUsed true. Takes the table.
  - cleanTable(): Sets isUsed false. Frees it.
  - toString(): "Table[number,status]". For printing.
  - Getters and setters for number and isUsed.

Methods make the simulation work by changing states and showing info.

## Conditional Statements
Conditionals decide what to do based on situations.

- In main: if (guests > 0 && guests <= 4 && !t.isUsed()) { reserve table } Checks guests and table free.
- Switch in for loop: switch(choice) { case 1: add dish... default: error } Picks dish.
- In while loop: if (choice >=1 && choice <=3) add dish. Checks valid choice.
- For cleaning: if (clear ==1 || noOrder) clean table. Decides based on input or no orders.

They control what happens next.

## Loops
Loops do things multiple times.

- For loop for menu: for (int i=0; i<menu.length; i++) print. Shows all items.
- For loop for ordering: for (int i=0; i<count; i++) get choice and add. Repeats for count.
- While loop: while (addMore==1) add dish and ask again. Keeps going if yes.
- For loop for staff array: for (int i=0; i<arr.length; i++) print if not null. Handles array.
- For loop for orders: for (int i=0; i<list.size(); i++) print. Lists orders.

Loops are great for lists and repeating actions.

## Inheritance Hierarchy
Inheritance shares code between classes.

- Staff is parent with name, age, basic methods.
- Waiter and Chef extend Staff, add their own stuff like tableCount or specialty, override methods to customize.
- Table is separate, no inheritance needed.
