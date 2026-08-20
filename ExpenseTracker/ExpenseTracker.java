import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.Month;

class Expense {
    int id;
    String date;
    String description;
    double amount;

    Expense(int id, String date, String description, double amount) {
        this.id = id;
        this.date = date;
        this.description = description;
        this.amount = amount;
    }
}

public class ExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {

        loadExpenses();

        if (args.length == 0) {
            System.out.println("Please enter a command.");
            return;
        }

        String command = args[0];

        if (command.equals("add")) {

            String description = "";
            double amount = 0;

            for (int i = 1; i < args.length; i++) {

                if (args[i].equals("--description") && i + 1 < args.length) {
                    description = args[i + 1];
                }

                if (args[i].equals("--amount") && i + 1 < args.length) {
                    amount = Double.parseDouble(args[i + 1]);
                }
            }

            addExpense(description, amount);

        } else if (command.equals("list")) {

            listExpenses();

        } else if (command.equals("summary")) {

            if (args.length >= 3 && args[1].equals("--month")) {

                int month = Integer.parseInt(args[2]);
                showMonthlySummary(month);

            } else {

                showSummary();
            }

        } else if (command.equals("delete")) {

            int id = 0;

            for (int i = 1; i < args.length; i++) {

                if (args[i].equals("--id") && i + 1 < args.length) {
                    id = Integer.parseInt(args[i + 1]);
                }
            }

            deleteExpense(id);

        } else if (command.equals("update")) {

            int id = 0;
            String description = "";
            double amount = 0;

            for (int i = 1; i < args.length; i++) {

                if (args[i].equals("--id") && i + 1 < args.length) {
                    id = Integer.parseInt(args[i + 1]);
                }

                if (args[i].equals("--description") && i + 1 < args.length) {
                    description = args[i + 1];
                }

                if (args[i].equals("--amount") && i + 1 < args.length) {
                    amount = Double.parseDouble(args[i + 1]);
                }
            }

            updateExpense(id, description, amount);

        } else {

            System.out.println("Unknown command.");
        }
    }

    static void addExpense(String description, double amount) {

        if (description.isEmpty()) {
            System.out.println("Description is required.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }

        int id = 1;

        if (!expenses.isEmpty()) {
            id = expenses.get(expenses.size() - 1).id + 1;
        }

        String date = LocalDate.now().toString();

        Expense newExpense = new Expense(id, date, description, amount);

        expenses.add(newExpense);

        saveExpenses();

        System.out.println("Expense added successfully (ID: " + id + ")");
    }

    static void listExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("ID   Date         Description   Amount");

        for (Expense expense : expenses) {

            System.out.println(
                    expense.id + "    " +
                    expense.date + "   " +
                    expense.description + "   $" +
                    expense.amount
            );
        }
    }

    static void updateExpense(int id, String newDescription, double newAmount) {

        for (Expense expense : expenses) {

            if (expense.id == id) {

                if (!newDescription.isEmpty()) {
                    expense.description = newDescription;
                }

                if (newAmount > 0) {
                    expense.amount = newAmount;
                }

                saveExpenses();

                System.out.println("Expense updated successfully");
                return;
            }
        }

        System.out.println("Expense ID not found");
    }

    static void deleteExpense(int id) {

        for (int i = 0; i < expenses.size(); i++) {

            if (expenses.get(i).id == id) {

                expenses.remove(i);

                saveExpenses();

                System.out.println("Expense deleted successfully");
                return;
            }
        }

        System.out.println("Expense ID not found");
    }

    static void showSummary() {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.amount;
        }

        System.out.println("Total expenses: $" + total);
    }

    static void showMonthlySummary(int month) {

        if (month < 1 || month > 12) {
            System.out.println("Month must be between 1 and 12.");
            return;
        }

        double total = 0;
        int currentYear = LocalDate.now().getYear();

        for (Expense expense : expenses) {

            LocalDate expenseDate = LocalDate.parse(expense.date);

            if (expenseDate.getMonthValue() == month &&
                expenseDate.getYear() == currentYear) {

                total += expense.amount;
            }
        }

        String monthName = Month.of(month).toString();

        System.out.println(
                "Total expenses for " +
                monthName +
                ": $" +
                total
        );
    }

    static void saveExpenses() {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Expense expense : expenses) {

                writer.println(
                        expense.id + "|" +
                        expense.date + "|" +
                        expense.description + "|" +
                        expense.amount
                );
            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving expenses.");
        }
    }

    static void loadExpenses() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|");

                int id = Integer.parseInt(parts[0]);
                String date = parts[1];
                String description = parts[2];
                double amount = Double.parseDouble(parts[3]);

                expenses.add(
                        new Expense(id, date, description, amount)
                );
            }

            scanner.close();

        } catch (Exception e) {

            System.out.println("Error loading expenses.");
        }
    }
}