import java.util.HashMap;

public class Ch8_4 {

    public static void main(String[] args) {

        // Outer HashMap = Employee Name
        // Inner HashMap = Day + Hours
        HashMap<String, HashMap<String, Integer>> employees = new HashMap<>();

        // Employee 1
        HashMap<String, Integer> emp1 = new HashMap<>();
        emp1.put("Su", 0);
        emp1.put("M", 5);
        emp1.put("T", 8);
        emp1.put("W", 3);
        emp1.put("Th", 2);
        emp1.put("F", 7);
        emp1.put("Sa", 3);
        employees.put("Employee 1", emp1);

        // Employee 2
        HashMap<String, Integer> emp2 = new HashMap<>();
        emp2.put("Su", 5);
        emp2.put("M", 2);
        emp2.put("T", 3);
        emp2.put("W", 2);
        emp2.put("Th", 4);
        emp2.put("F", 2);
        emp2.put("Sa", 2);
        employees.put("Employee 2", emp2);

        // Employee 3
        HashMap<String, Integer> emp3 = new HashMap<>();
        emp3.put("Su", 7);
        emp3.put("M", 6);
        emp3.put("T", 2);
        emp3.put("W", 3);
        emp3.put("Th", 8);
        emp3.put("F", 7);
        emp3.put("Sa", 6);
        employees.put("Employee 3", emp3);

        // Employee 4
        HashMap<String, Integer> emp4 = new HashMap<>();
        emp4.put("Su", 4);
        emp4.put("M", 7);
        emp4.put("T", 8);
        emp4.put("W", 5);
        emp4.put("Th", 7);
        emp4.put("F", 2);
        emp4.put("Sa", 8);
        employees.put("Employee 4", emp4);

        // Employee 5
        HashMap<String, Integer> emp5 = new HashMap<>();
        emp5.put("Su", 2);
        emp5.put("M", 4);
        emp5.put("T", 3);
        emp5.put("W", 6);
        emp5.put("Th", 4);
        emp5.put("F", 6);
        emp5.put("Sa", 7);
        employees.put("Employee 5", emp5);

        // Employee 6
        HashMap<String, Integer> emp6 = new HashMap<>();
        emp6.put("Su", 3);
        emp6.put("M", 3);
        emp6.put("T", 7);
        emp6.put("W", 8);
        emp6.put("Th", 2);
        emp6.put("F", 6);
        emp6.put("Sa", 8);
        employees.put("Employee 6", emp6);

        // Employee 7
        HashMap<String, Integer> emp7 = new HashMap<>();
        emp7.put("Su", 6);
        emp7.put("M", 5);
        emp7.put("T", 8);
        emp7.put("W", 6);
        emp7.put("Th", 7);
        emp7.put("F", 5);
        emp7.put("Sa", 4);
        employees.put("Employee 7", emp7);

        // Display table
        System.out.println("--------------------------------------------------");
        System.out.printf("%-15s %-15s %-10s\n",
                "Name", "Total Hours", "Salary");
        System.out.println("--------------------------------------------------");

        // Loop through employees
        for (String name : employees.keySet()) {

            int totalHours = 0;

            // Get inner HashMap
            HashMap<String, Integer> workHours = employees.get(name);

            // Add all daily hours
            for (int hours : workHours.values()) {
                totalHours += hours;
            }

            // Salary calculation
            int salary;

            //check if totalHour <= 30 * 5
            //if totalHour > 30 ((totalHour - 30) * 10)
            if (totalHours <= 30) {
                salary = totalHours * 5;
            } else {
                int overtime = totalHours - 30;
                salary = (30 * 5) + (overtime * 10);
            }

            // Print result by getting name totalHours and salary
            System.out.printf("%-15s %-15d %-10d\n",
                    name, totalHours, salary);
        }

        System.out.println("--------------------------------------------------");
    }
}