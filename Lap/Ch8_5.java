import java.util.HashMap;
import java.util.Scanner;

public class Ch8_5 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Outer HashMap
        // Key = Employee ID
        // Value = Another HashMap containing employee details
        HashMap<Integer, HashMap<String, Object>> employees = new HashMap<>();

        // Add 3 employees
        //employee 1
        HashMap<String, Object> emp1 = new HashMap<>();
        emp1.put("name", "Chan Dara");
        emp1.put("salary", 800.0);
        emp1.put("department", "ITE");
        employees.put(1, emp1);

        //employee 2
        HashMap<String, Object> emp2 = new HashMap<>();
        emp2.put("name", "Sok Sophea");
        emp2.put("salary", 900.0);
        emp2.put("department", "BioE");
        employees.put(2, emp2);

        //employee 3
        HashMap<String, Object> emp3 = new HashMap<>();
        emp3.put("name", "Keo Tola");
        emp3.put("salary", 500.0);
        emp3.put("department", "TEE");
        employees.put(3, emp3);

        int choice;
        //this program will ask user to choose a choice 
        do {

            // Menu
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Display all employees");
            System.out.println("2. Add new employee");
            System.out.println("3. Delete employee by id");
            System.out.println("4. Update employee by id");
            System.out.println("5. Search employee by id");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                // Display all employees
                case 1:

                    System.out.println("------------------------------------------------------------");
                    System.out.printf("%-5s %-15s %-10s %-15s\n",
                            "ID", "Name", "Salary", "Department");
                    System.out.println("------------------------------------------------------------");

                    for (Integer id : employees.keySet()) {

                        HashMap<String, Object> emp = employees.get(id);

                        System.out.printf("%-5d %-15s %-10.2f %-15s\n",
                                id,
                                emp.get("name"),
                                (Double) emp.get("salary"),
                                emp.get("department"));
                    }

                    System.out.println("------------------------------------------------------------");

                    break;

                // Add new employee
                case 2:

                    System.out.print("Enter ID: ");
                    int newId = input.nextInt();
                    input.nextLine(); //clear buffer

                    System.out.print("Enter Name: ");
                    String newName = input.nextLine();

                    System.out.print("Enter Salary: ");
                    double newSalary = input.nextDouble();
                    input.nextLine();

                    System.out.print("Enter Department: ");
                    String newDepartment = input.nextLine();

                    HashMap<String, Object> newEmp = new HashMap<>();

                    newEmp.put("name", newName);
                    newEmp.put("salary", newSalary);
                    newEmp.put("department", newDepartment);

                    employees.put(newId, newEmp);

                    System.out.println("Employee added successfully!");

                    break;

                // Delete employee by id
                case 3:

                    System.out.print("Enter employee ID to delete: ");
                    int deleteId = input.nextInt();

                    if (employees.containsKey(deleteId)) {

                        employees.remove(deleteId);

                        System.out.println("Employee deleted successfully!");
                    }
                    else {

                        System.out.println("Employee ID not found!");
                    }

                    break;

                // Update employee by id
                case 4:

                    System.out.print("Enter employee ID to update: ");
                    int updateId = input.nextInt();
                    input.nextLine();

                    if (employees.containsKey(updateId)) {

                        HashMap<String, Object> emp = employees.get(updateId);

                        System.out.print("Enter new name: ");
                        String updateName = input.nextLine();

                        System.out.print("Enter new salary: ");
                        double updateSalary = input.nextDouble();
                        input.nextLine();

                        System.out.print("Enter new department: ");
                        String updateDepartment = input.nextLine();

                        emp.put("name", updateName);
                        emp.put("salary", updateSalary);
                        emp.put("department", updateDepartment);

                        System.out.println("Employee updated successfully!");
                    }
                    else {

                        System.out.println("Employee ID not found!");
                    }

                    break;

                // Search employee by id
                case 5:

                    System.out.print("Enter employee ID to search: ");
                    int searchId = input.nextInt();

                    if (employees.containsKey(searchId)) {

                        HashMap<String, Object> emp = employees.get(searchId);

                        System.out.println("------------------------------------------------------------");
                        System.out.printf("%-5s %-15s %-10s %-15s\n",
                                "ID", "Name", "Salary", "Department");
                        System.out.println("------------------------------------------------------------");

                        System.out.printf("%-5d %-15s %-10.2f %-15s\n",
                                searchId,
                                emp.get("name"),
                                (Double) emp.get("salary"),
                                emp.get("department"));

                        System.out.println("------------------------------------------------------------");
                    }
                    else {

                        System.out.println("Employee ID not found!");
                    }

                    break;

                // Exit
                case 6:

                    System.out.println("Program terminated.");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        input.close();
    }

}