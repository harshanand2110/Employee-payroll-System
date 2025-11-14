import java.util.*;

// Abstract base class for all employees
abstract class Employee {
    protected int employeeId;
    protected String name;
    protected String department;
    protected double baseSalary;

    // Constructor
    public Employee(int employeeId, String name, String department, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.baseSalary = baseSalary;
    }

    // Getters and Setters (Encapsulation)
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    // Abstract methods - must be implemented by subclasses (Abstraction)
    public abstract double calculateSalary();
    public abstract String getEmployeeType();

    // Common method for all employees
    public void displayInfo() {
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("ID: " + employeeId + " | Name: " + name);
        System.out.println("Department: " + department + " | Type: " + getEmployeeType());
        System.out.println("Monthly Salary: $" + String.format("%.2f", calculateSalary()));
    }

    @Override
    public String toString() {
        return "Employee{ID=" + employeeId + ", name='" + name + "', type=" + getEmployeeType() + "}";
    }
}

// Full-time employee class (Inheritance)
class FullTimeEmployee extends Employee {
    private double bonus;
    private double benefits;

    public FullTimeEmployee(int employeeId, String name, String department,
                            double baseSalary, double bonus, double benefits) {
        super(employeeId, name, department, baseSalary);
        this.bonus = bonus;
        this.benefits = benefits;
    }

    // Getters and Setters
    public double getBonus() {
        return bonus;
    }

    public double getBenefits() {
        return benefits;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public void setBenefits(double benefits) {
        this.benefits = benefits;
    }

    // Polymorphism - method overriding
    @Override
    public double calculateSalary() {
        return baseSalary + bonus + benefits;
    }

    @Override
    public String getEmployeeType() {
        return "Full-Time";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Base Salary: $" + String.format("%.2f", baseSalary));
        System.out.println("Bonus: $" + String.format("%.2f", bonus));
        System.out.println("Benefits: $" + String.format("%.2f", benefits));
    }
}

// Part-time employee class (Inheritance)
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(int employeeId, String name, String department,
                            double hourlyRate, int hoursWorked) {
        super(employeeId, name, department, 0); // baseSalary is 0 for part-time
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Getters and Setters
    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String getEmployeeType() {
        return "Part-Time";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Hourly Rate: $" + String.format("%.2f", hourlyRate));
        System.out.println("Hours Worked: " + hoursWorked);
    }
}

// Contract employee class (Inheritance)
class ContractEmployee extends Employee {
    private double contractAmount;
    private int contractMonths;

    public ContractEmployee(int employeeId, String name, String department,
                            double contractAmount, int contractMonths) {
        super(employeeId, name, department, 0);
        this.contractAmount = contractAmount;
        this.contractMonths = contractMonths;
    }

    // Getters and Setters
    public double getContractAmount() {
        return contractAmount;
    }

    public int getContractMonths() {
        return contractMonths;
    }

    public void setContractAmount(double contractAmount) {
        this.contractAmount = contractAmount;
    }

    public void setContractMonths(int contractMonths) {
        this.contractMonths = contractMonths;
    }

    @Override
    public double calculateSalary() {
        return contractMonths > 0 ? contractAmount / contractMonths : 0;
    }

    @Override
    public String getEmployeeType() {
        return "Contract";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Total Contract: $" + String.format("%.2f", contractAmount));
        System.out.println("Contract Duration: " + contractMonths + " months");
    }
}

// Payroll System class to manage all employees
class PayrollSystemManager {
    private List<Employee> employees;
    private Scanner scanner;

    public PayrollSystemManager() {
        employees = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // Add employee to the system
    public void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("✓ Employee added successfully!");
    }

    // Remove employee by ID
    public boolean removeEmployee(int employeeId) {
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Employee emp = iterator.next();
            if (emp.getEmployeeId() == employeeId) {
                iterator.remove();
                System.out.println("✓ Employee removed successfully!");
                return true;
            }
        }
        System.out.println("✗ Employee not found!");
        return false;
    }

    // Find employee by ID
    public Employee findEmployee(int employeeId) {
        for (Employee emp : employees) {
            if (emp.getEmployeeId() == employeeId) {
                return emp;
            }
        }
        return null;
    }

    // Display all employees
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees in the system.");
            return;
        }

        System.out.println("\n🏢 ALL EMPLOYEES IN PAYROLL SYSTEM 🏢");
        for (Employee emp : employees) {
            emp.displayInfo();
        }
    }

    // Calculate total payroll
    public double calculateTotalPayroll() {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.calculateSalary();
        }
        return total;
    }

    // Display payroll summary
    public void displayPayrollSummary() {
        System.out.println("\n📊 PAYROLL SUMMARY 📊");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        int fullTimeCount = 0, partTimeCount = 0, contractCount = 0;
        double fullTimeTotal = 0, partTimeTotal = 0, contractTotal = 0;

        for (Employee emp : employees) {
            double salary = emp.calculateSalary();
            if (emp instanceof FullTimeEmployee) {
                fullTimeCount++;
                fullTimeTotal += salary;
            } else if (emp instanceof PartTimeEmployee) {
                partTimeCount++;
                partTimeTotal += salary;
            } else if (emp instanceof ContractEmployee) {
                contractCount++;
                contractTotal += salary;
            }
        }

        System.out.println("Full-Time Employees: " + fullTimeCount + " | Total: $" + String.format("%.2f", fullTimeTotal));
        System.out.println("Part-Time Employees: " + partTimeCount + " | Total: $" + String.format("%.2f", partTimeTotal));
        System.out.println("Contract Employees: " + contractCount + " | Total: $" + String.format("%.2f", contractTotal));
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TOTAL EMPLOYEES: " + employees.size());
        System.out.println("TOTAL MONTHLY PAYROLL: $" + String.format("%.2f", calculateTotalPayroll()));
    }

    // Interactive menu system
    public void showMenu() {
        while (true) {
            System.out.println("\n🏢 PAYROLL MANAGEMENT SYSTEM 🏢");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. Add Contract Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Find Employee by ID");
            System.out.println("6. Remove Employee");
            System.out.println("7. Show Payroll Summary");
            System.out.println("8. Exit");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addFullTimeEmployee();
                    break;
                case 2:
                    addPartTimeEmployee();
                    break;
                case 3:
                    addContractEmployee();
                    break;
                case 4:
                    displayAllEmployees();
                    break;
                case 5:
                    findEmployeeById();
                    break;
                case 6:
                    removeEmployeeById();
                    break;
                case 7:
                    displayPayrollSummary();
                    break;
                case 8:
                    System.out.println("Thank you for using Payroll Management System!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void addFullTimeEmployee() {
        System.out.println("\n--- Add Full-Time Employee ---");
        System.out.print("Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (findEmployee(id) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Department: ");
        String dept = scanner.nextLine();
        System.out.print("Base Salary: $");
        double salary = scanner.nextDouble();
        System.out.print("Bonus: $");
        double bonus = scanner.nextDouble();
        System.out.print("Benefits: $");
        double benefits = scanner.nextDouble();

        addEmployee(new FullTimeEmployee(id, name, dept, salary, bonus, benefits));
    }

    private void addPartTimeEmployee() {
        System.out.println("\n--- Add Part-Time Employee ---");
        System.out.print("Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (findEmployee(id) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Department: ");
        String dept = scanner.nextLine();
        System.out.print("Hourly Rate: $");
        double rate = scanner.nextDouble();
        System.out.print("Hours Worked: ");
        int hours = scanner.nextInt();

        addEmployee(new PartTimeEmployee(id, name, dept, rate, hours));
    }

    private void addContractEmployee() {
        System.out.println("\n--- Add Contract Employee ---");
        System.out.print("Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (findEmployee(id) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Department: ");
        String dept = scanner.nextLine();
        System.out.print("Contract Amount: $");
        double amount = scanner.nextDouble();
        System.out.print("Contract Duration (months): ");
        int months = scanner.nextInt();

        addEmployee(new ContractEmployee(id, name, dept, amount, months));
    }

    private void findEmployeeById() {
        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        Employee emp = findEmployee(id);

        if (emp != null) {
            System.out.println("\n--- Employee Found ---");
            emp.displayInfo();
        } else {
            System.out.println("Employee not found!");
        }
    }

    private void removeEmployeeById() {
        System.out.print("Enter Employee ID to remove: ");
        int id = scanner.nextInt();
        removeEmployee(id);
    }
}

// Main class to run the application
public class PayrollSystemApp {
    public static void main(String[] args) {
        PayrollSystemManager payroll = new PayrollSystemManager();

        // Add some sample employees for demonstration
        payroll.addEmployee(new FullTimeEmployee(101, "Alice Johnson", "Engineering", 5000, 1000, 500));
        payroll.addEmployee(new PartTimeEmployee(102, "Bob Smith", "Marketing", 25, 80));
        payroll.addEmployee(new ContractEmployee(103, "Carol Williams", "Design", 15000, 6));
        payroll.addEmployee(new FullTimeEmployee(104, "David Brown", "HR", 4500, 800, 400));
        System.out.println("pay🎉 Welcome to Payroll Management System!");
        System.out.println("Sample employees have been added for demonstration.");

        // Start the interactive menu
        payroll.showMenu();
    }
}