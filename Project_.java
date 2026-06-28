import java.util.*;

public class Project {
    // Simple input class
    static class In {
        private static Scanner scanner = new Scanner(System.in);

        public static String readString() {
            return scanner.next();
        }

        public static int readInt() {
            try {
                return scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Input error! Please enter an integer.");
                scanner.next();
                return 0;
            }
        }
    }

    // Parent class: Staff
    static class Staff {
        private String name;
        private int age;

        public Staff(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }

        // Method 1: return info
        public String getInfo() {
            return "Staff: " + name + ", Age: " + age;
        }

        // Method 2: change age
        public void changeAge(int delta) {
            this.age += delta;
        }
    }

    // Child class 1: Waiter
    static class Waiter extends Staff {
        private int tableCount;

        public Waiter(String name, int age, int tableCount) {
            super(name, age);
            this.tableCount = tableCount;
        }

        public int getTableCount() { return tableCount; }
        public void setTableCount(int count) { this.tableCount = count; }

        @Override
        public String getInfo() {
            return "Waiter: " + super.getName() + ", Age: " + super.getAge() + ", Tables: " + tableCount;
        }

        @Override
        public void changeAge(int delta) {
            super.changeAge(delta);
            this.tableCount += Math.max(0, delta);
        }

        @Override
        public String toString() {
            return "Waiter[" + getName() + "," + getAge() + "," + tableCount + "]";
        }
    }

    // Child class 2: Chef
    static class Chef extends Staff {
        private String specialty;

        public Chef(String name, int age, String specialty) {
            super(name, age);
            this.specialty = specialty;
        }

        public String getSpecialty() { return specialty; }
        public void setSpecialty(String s) { this.specialty = s; }

        @Override
        public String getInfo() {
            return "Chef: " + super.getName() + ", Age: " + super.getAge() + ", Specialty: " + specialty;
        }

        @Override
        public void changeAge(int delta) {
            super.changeAge(delta);
        }

        @Override
        public String toString() {
            return "Chef[" + getName() + "," + getAge() + "," + specialty + "]";
        }
    }

    // Standalone class: Table
    static class Table {
        private int number;
        private boolean isUsed;

        public Table(int number, boolean isUsed) {
            this.number = number;
            this.isUsed = isUsed;
        }

        public int getNumber() { return number; }
        public void setNumber(int n) { this.number = n; }
        public boolean isUsed() { return isUsed; }
        public void setUsed(boolean used) { this.isUsed = used; }

        public void useTable() { this.isUsed = true; }
        public void cleanTable() { this.isUsed = false; }

        @Override
        public String toString() {
            return "Table[" + number + "," + (isUsed ? "Occupied" : "Free") + "]";
        }
    }

    public static void main(String[] args) {
        // 1. Menu array
        String[] menu = {"Fish-Flavored Shredded Pork", "Kung Pao Chicken", "Hot and Sour Soup"};
        System.out.println("=== Menu ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i+1) + ". " + menu[i]);
        }

        // 2. Create objects
        Waiter w = new Waiter("Xiao Wang", 22, 3);
        Chef c = new Chef("Lao Li", 35, "Sichuan");
        Table t = new Table(8, false);
        System.out.println("\n" + w);
        System.out.println(c);
        System.out.println(t);

        // 3. Input number of guests
        System.out.print("\nEnter number of guests: ");
        int guests = In.readInt();

        // Simple if check, only up to 4 people can book
        if (guests > 0 && guests <= 4 && !t.isUsed()) {
            t.useTable();
            w.changeAge(1);
            System.out.println("Table reserved successfully!");
        } else {
            System.out.println("Cannot reserve! Maybe too many guests or table already occupied.");
        }

        // 4. HashMap to store orders
        HashMap<Integer, ArrayList<String>> orders = new HashMap<>();
        orders.put(t.getNumber(), new ArrayList<String>());

        // 5. Order dishes - for loop
        System.out.print("How many dishes? ");
        int count = In.readInt();
        for (int i = 0; i < count; i++) {
            System.out.print("Select dish number (1-3): ");
            int choice = In.readInt();
            switch (choice) {
                case 1: orders.get(t.getNumber()).add(menu[0]); break;
                case 2: orders.get(t.getNumber()).add(menu[1]); break;
                case 3: orders.get(t.getNumber()).add(menu[2]); break;
                default: System.out.println("Dish not available!");
            }
        }

        // 6. Add more dishes - while loop
        System.out.print("Add more dishes? (1=Yes, 2=No): ");
        int addMore = In.readInt();
        while (addMore == 1) {
            System.out.print("Which dish to add? ");
            int choice = In.readInt();
            if (choice >= 1 && choice <= 3) {
                orders.get(t.getNumber()).add(menu[choice-1]);
            }
            System.out.print("Continue adding? (1=Yes, 2=No): ");
            addMore = In.readInt();
        }

        // 7. Object array with null
        Staff[] arr = new Staff[3];
        arr[0] = w;
        arr[1] = c;
        arr[2] = null;
        System.out.println("\n=== Staff Schedule ===");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                System.out.println(arr[i].getInfo());
            } else {
                System.out.println("Vacant slot");
            }
        }

        // 8. Exception handling
        try {
            if (arr[2] == null) {
                System.out.println("Note: Third slot is empty");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Exception demo completed.");
        }

        // 9. Display orders
        System.out.println("\n=== Orders ===");
        ArrayList<String> list = orders.get(t.getNumber());
        for (int i = 0; i < list.size(); i++) {
            System.out.println("- " + list.get(i));
        }

        // 10. Chef gains experience
        c.changeAge(list.size());

        // 11. Clean table
        boolean noOrder = list.isEmpty();
        System.out.print("\nClean table? (1=Clean, 2=Keep): ");
        int clear = In.readInt();
        if (clear == 1 || noOrder) {
            t.cleanTable();
            System.out.println("Table cleaned.");
        }

        // 12. Final status
        System.out.println("\n=== Final Status ===");
        System.out.println(w);
        System.out.println(c);
        System.out.println(t);
    }
}