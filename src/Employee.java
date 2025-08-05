import java.util.Scanner;

public class Employee {
    int id;
    String name;
    String department;
    TrainingModule trainingModule;

    public Employee() {
        this(0, "Unknown", "Unknown");  // Constructor chaining
    }

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public void readDetails(Scanner sc) {
        System.out.print("Enter Employee Name: ");
        this.name = sc.nextLine();

        String empId;
        do {
            System.out.print("Enter Employee ID: ");
            empId = sc.nextLine();
            if (!EmployeeUtils.validateID(empId)) {
                System.out.println("Invalid ID! Must be numeric and 5 digits.");
            }
        } while (!EmployeeUtils.validateID(empId));
        this.id = Integer.parseInt(empId);

        System.out.print("Enter Department: ");
        this.department = sc.nextLine();
    }

    public void showDetails() {
        System.out.println("\nEmployee Info:");
        System.out.printf("Name: %s | ID: %05d | Department: %s\n", name, id, department);
        System.out.println("Valid ID: " + EmployeeUtils.validateID(String.valueOf(id)));
    }

    public int calculateBonus(int base) {
        return base / 10; // example: 10% bonus
    }

    public int calculateBonus(int base, int rating) {
        // Higher rating = higher bonus (simple example)
        return (base / 10) * rating;
    }
}
