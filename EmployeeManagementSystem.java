import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * ============================================================
 * EmployeeManagementSystem.java
 * ============================================================
 * Demonstrates the Java Function interface and Streams API
 * through practical employee data processing operations.
 *
 * Operations covered:
 *   1. Store employee dataset in a collection
 *   2. Function interface: concatenate name + department
 *   3. Streams: generate new collection of concatenated strings
 *   4. Streams: calculate average salary
 *   5. Filter: employees above age threshold
 *   6. Bonus: salary statistics, department grouping,
 *             top earner, sorted views
 *
 * HOW TO RUN:
 *   javac EmployeeManagementSystem.java
 *   java  EmployeeManagementSystem
 * ============================================================
 */
public class EmployeeManagementSystem {

    // ── Employee Model ────────────────────────────────────────

    /**
     * Represents a company employee with name, age,
     * department, and salary attributes.
     */
    static class Employee {
        private String name;
        private int    age;
        private String department;
        private double salary;

        /**
         * Constructs an Employee with all required attributes.
         *
         * @param name       full name of the employee
         * @param age        age in years
         * @param department department name
         * @param salary     annual salary in USD
         */
        public Employee(String name, int age, String department, double salary) {
            this.name       = name;
            this.age        = age;
            this.department = department;
            this.salary     = salary;
        }

        // Getters
        public String getName()       { return name; }
        public int    getAge()        { return age; }
        public String getDepartment() { return department; }
        public double getSalary()     { return salary; }

        @Override
        public String toString() {
            return String.format("%-20s | Age: %2d | Dept: %-15s | Salary: $%,.2f",
                name, age, department, salary);
        }
    }

    // ── Main Method ───────────────────────────────────────────

    /**
     * Entry point — runs all six operations in sequence,
     * printing clearly labelled results for each.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // ── STEP 1: Dataset ─────────────────────────────────
        printHeader("STEP 1: Employee Dataset (Stored in ArrayList)");

        /**
         * The dataset is stored in an ArrayList<Employee>.
         * ArrayList is chosen because it supports sequential
         * stream processing and maintains insertion order.
         */
        List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("Alice Johnson",    34, "Engineering",    92000.00),
            new Employee("Bob Smith",        28, "Marketing",      65000.00),
            new Employee("Carla Diaz",       41, "Engineering",   110000.00),
            new Employee("David Nkosi",      25, "HR",             48000.00),
            new Employee("Eva Müller",       37, "Finance",        87000.00),
            new Employee("Frank Chen",       52, "Engineering",   125000.00),
            new Employee("Grace Osei",       29, "Marketing",      61000.00),
            new Employee("Henry Martins",    45, "Finance",        98000.00),
            new Employee("Isabela Torres",   31, "HR",             55000.00),
            new Employee("James Okafor",     38, "Engineering",   105000.00)
        ));

        employees.forEach(System.out::println);
        System.out.println("  Total employees: " + employees.size());

        // ── STEP 2: Function Interface ───────────────────────
        printHeader("STEP 2: Function Interface  Name + Department");

        /**
         * The Function<T, R> interface represents a function
         * that accepts one argument of type T and returns a
         * result of type R.
         *
         * Here: T = Employee, R = String
         *
         * The lambda expression (e -> ...) provides the
         * implementation of the single abstract method apply().
         */
        Function<Employee, String> nameAndDept =
            employee -> employee.getName() + " — " + employee.getDepartment();

        // Demonstrate the Function on a single employee
        System.out.println("  Applying Function to first employee:");
        System.out.println("  Input  : " + employees.get(0));
        System.out.println("  Output : " + nameAndDept.apply(employees.get(0)));

        // ── STEP 3: Stream → New Collection ─────────────────
        printHeader("STEP 3: Stream — Collect Concatenated Strings");

        /**
         * Stream pipeline:
         *   stream()    — creates a sequential stream from the list
         *   map()       — applies the Function to each Employee,
         *                 transforming Stream<Employee> to Stream<String>
         *   collect()   — terminal operation that gathers results
         *                 into a new List<String>
         *
         * This demonstrates lazy evaluation: the map() transformation
         * is only executed when collect() (a terminal operation) is called.
         */
        List<String> nameAndDeptList = employees.stream()
            .map(nameAndDept)
            .collect(Collectors.toList());

        System.out.println("  Concatenated Name — Department strings:");
        nameAndDeptList.forEach(s -> System.out.println("    » " + s));

        // ── STEP 4: Average Salary ───────────────────────────
        printHeader("STEP 4: Stream — Average Salary Calculation");

        /**
         * mapToDouble() converts Stream<Employee> to a
         * DoubleStream, enabling numeric aggregation methods.
         *
         * average() returns an OptionalDouble — it uses Optional
         * because an empty stream would have no average.
         *
         * orElse(0.0) safely handles the empty-stream edge case.
         */
        double averageSalary = employees.stream()
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0.0);

        System.out.printf("  Average Salary (all employees): $%,.2f%n", averageSalary);

        // ── STEP 5: Filter by Age Threshold ─────────────────
        printHeader("STEP 5: Filter — Employees Above Age 30");

        final int AGE_THRESHOLD = 30;

        /**
         * Stream pipeline with filter():
         *   filter()  — intermediate operation; keeps only elements
         *               that match the predicate (age > 30)
         *   collect() — terminal operation; gathers into a new List
         *
         * The original 'employees' list is NOT modified — streams
         * produce a new collection without mutating the source.
         */
        List<Employee> seniorEmployees = employees.stream()
            .filter(e -> e.getAge() > AGE_THRESHOLD)
            .collect(Collectors.toList());

        System.out.println("  Employees older than " + AGE_THRESHOLD + ":");
        seniorEmployees.forEach(e -> System.out.println("    » " + e));
        System.out.println("  Count: " + seniorEmployees.size() + " out of "
            + employees.size() + " total employees");

        // Average salary of filtered group
        double seniorAvgSalary = seniorEmployees.stream()
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0.0);
        System.out.printf("  Average Salary (age > %d): $%,.2f%n",
            AGE_THRESHOLD, seniorAvgSalary);

        // ── BONUS FEATURES ───────────────────────────────────

        // BONUS 1: Salary statistics using IntSummaryStatistics equivalent
        printHeader("BONUS 1: Salary Statistics — min, max, sum, count");

        /**
         * DoubleSummaryStatistics aggregates multiple statistics
         * in a single stream pass — more efficient than running
         * separate streams for each metric.
         */
        DoubleSummaryStatistics salaryStats = employees.stream()
            .mapToDouble(Employee::getSalary)
            .summaryStatistics();

        System.out.printf("  Minimum Salary : $%,.2f%n", salaryStats.getMin());
        System.out.printf("  Maximum Salary : $%,.2f%n", salaryStats.getMax());
        System.out.printf("  Total Payroll  : $%,.2f%n", salaryStats.getSum());
        System.out.printf("  Average Salary : $%,.2f%n", salaryStats.getAverage());
        System.out.println("  Employee Count : " + salaryStats.getCount());

        // BONUS 2: Group employees by department
        printHeader("BONUS 2: Group Employees by Department");

        /**
         * Collectors.groupingBy() is a powerful terminal operation
         * that partitions the stream into a Map<K, List<V>> using
         * a classifier function.
         */
        Map<String, List<Employee>> byDepartment = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment));

        byDepartment.forEach((dept, empList) -> {
            System.out.println("  " + dept + " (" + empList.size() + " employees):");
            empList.forEach(e -> System.out.println("      - " + e.getName()));
        });

        // BONUS 3: Top earner per department using Function composition
        printHeader("BONUS 3: Top Earner Per Department (Function + Stream)");

        /**
         * Collectors.groupingBy() combined with Collectors.maxBy()
         * finds the highest-paid employee in each department in
         * one efficient stream pass.
         */
        Map<String, Optional<Employee>> topEarners = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
            ));

        topEarners.forEach((dept, emp) ->
            emp.ifPresent(e -> System.out.printf(
                "  %-15s → %-20s ($%,.2f)%n",
                dept, e.getName(), e.getSalary())));

        // BONUS 4: Function.andThen() — function composition
        printHeader("BONUS 4: Function.andThen() — Function Composition");

        /**
         * Function.andThen() chains two functions together.
         * The output of the first function becomes the input
         * of the second — demonstrating functional composition.
         *
         * nameAndDept:     Employee → "Name — Dept"
         * addSalaryInfo:   String   → "Name — Dept | $salary"
         * fullInfo:        Employee → "Name — Dept | $salary"  (composed)
         */
        Function<String, String> addSalaryInfo = s -> {
            // Find the employee whose name matches the start of s
            String empName = s.split(" — ")[0];
            Optional<Employee> match = employees.stream()
                .filter(e -> e.getName().equals(empName))
                .findFirst();
            return match.map(e -> s + String.format(" | Salary: $%,.2f", e.getSalary()))
                        .orElse(s);
        };

        Function<Employee, String> fullInfo = nameAndDept.andThen(addSalaryInfo);

        System.out.println("  Composed Function output (nameAndDept.andThen(addSalaryInfo)):");
        employees.stream()
            .map(fullInfo)
            .forEach(s -> System.out.println("    » " + s));

        // BONUS 5: Sorted employees by salary descending
        printHeader("BONUS 5: Employees Sorted by Salary (Descending)");

        employees.stream()
            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
            .forEach(e -> System.out.println("    " + e));

        printHeader("ALL OPERATIONS COMPLETE");
        System.out.println("  Function interface and Streams demonstrated successfully.");
    }

    // ── Utility ───────────────────────────────────────────────

    /**
     * Prints a formatted section header for console output clarity.
     *
     * @param title the section title to display
     */
    static void printHeader(String title) {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║  " + title);
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }
}
