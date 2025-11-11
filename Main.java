import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a scanner object to take input

        // Create an object of the Employee class
        Employee emp = new Employee();

        // ===== Step 1: Get Employee Information =====
        System.out.println("Enter Employee Name:");
        String name = input.nextLine();

        System.out.println("Enter Date of Birth:");
        String dob = input.nextLine();

        System.out.println("Enter Address:");
        String address = input.nextLine();

        System.out.println("Enter Bank Account Number:");
        String bankAcc = input.nextLine();

        System.out.println("Enter Designation:");
        String designation = input.nextLine();

        System.out.println("Enter Department:");
        String department = input.nextLine();

        System.out.println("Enter Joining Date:");
        String joiningDate = input.nextLine();

        System.out.println("Enter Tax Info:");
        String taxInfo = input.nextLine();

        // Set employee details using the object
        emp.setEmployeeDetails(name, dob, address, bankAcc, designation, department, joiningDate, taxInfo);

        // ===== Step 2: Get Salary Details =====
        System.out.println("\nEnter Basic Salary:");
        double basic = input.nextDouble();

        System.out.println("Enter HRA (House Rent Allowance):");
        double hra = input.nextDouble();

        System.out.println("Enter Other Allowances:");
        double allowance = input.nextDouble();

        System.out.println("Enter Deductions (like tax, loans):");
        double deductions = input.nextDouble();

        // Set salary details using the object
        emp.setSalaryDetails(basic, hra, allowance, deductions);

        // ===== Step 3: Get Attendance Details =====
        System.out.println("\nEnter Total Working Days in the Month:");
        int totalDays = input.nextInt();

        System.out.println("Enter Days Present:");
        int presentDays = input.nextInt();

        System.out.println("Enter Leaves Taken:");
        int leaveDays = input.nextInt();

        // Set attendance details using the object
        emp.setAttendance(totalDays, presentDays, leaveDays);

        // ===== Step 4: Show Everything =====
        emp.displayEmployeeDetails();      // Show employee info
        emp.displaySalaryDetails();        // Show salary info
        emp.displayAttendanceDetails();    // Show attendance info

        // ===== Step 5: Generate Final Payslip =====
        emp.generatePayslip();

        input.close(); // Close the scanner
    }
}
