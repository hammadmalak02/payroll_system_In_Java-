
public class Employee {
    // ======= Personal Information =======
    String name;
    String dateOfBirth;
    String address;
    String bankAccountNumber;
    String designation;
    String department;
    String joiningDate;
    String taxInfo;

    // ======= Salary Information =======
    double basicSalary;
    double hra;
    double otherAllowance;
    double deductions;
    double netSalary;

    // ======= Attendance Information =======
    int totalWorkingDays;
    int daysPresent;
    int leavesTaken;
    int daysAbsent;
    double attendancePercentage;

    // ======= Method to Set Employee Details =======
    public void setEmployeeDetails(String name, String dob, String address,
                                   String bankAcc, String designation, String department,
                                   String joiningDate, String taxInfo) {
        this.name = name;
        this.dateOfBirth = dob;
        this.address = address;
        this.bankAccountNumber = bankAcc;
        this.designation = designation;
        this.department = department;
        this.joiningDate = joiningDate;
        this.taxInfo = taxInfo;
    }

    // ======= Method to Set Salary Details =======
    public void setSalaryDetails(double basic, double hra, double allowance, double deductions) {
        this.basicSalary = basic;
        this.hra = hra;
        this.otherAllowance = allowance;
        this.deductions = deductions;

        this.netSalary = (basicSalary + hra + otherAllowance) - deductions;
    }

    // ======= Method to Set Attendance Details =======
    public void setAttendance(int totalDays, int presentDays, int leaveDays) {
        this.totalWorkingDays = totalDays;
        this.daysPresent = presentDays;
        this.leavesTaken = leaveDays;

        this.daysAbsent = totalWorkingDays - daysPresent - leavesTaken;

        if (totalWorkingDays > 0) {
            this.attendancePercentage = ((double) daysPresent / totalWorkingDays) * 100;
        } else {
            this.attendancePercentage = 0;
        }
    }

    // ======= Method to Display Employee Info =======
    public void displayEmployeeDetails() {
        System.out.println("\n----- Employee Details -----");
        System.out.println("Name: " + name);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Address: " + address);
        System.out.println("Bank Account Number: " + bankAccountNumber);
        System.out.println("Designation: " + designation);
        System.out.println("Department: " + department);
        System.out.println("Joining Date: " + joiningDate);
        System.out.println("Tax Info: " + taxInfo);
    }

    // ======= Method to Display Salary Info =======
    public void displaySalaryDetails() {
        System.out.println("\n----- Salary Details -----");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA (House Rent Allowance): " + hra);
        System.out.println("Other Allowances: " + otherAllowance);
        System.out.println("Deductions (Tax, etc.): " + deductions);
        System.out.println("--------------------------");
        System.out.println("Net Salary: " + netSalary);
    }

    // ======= Method to Display Attendance Info =======
    public void displayAttendanceDetails() {
        System.out.println("\n----- Attendance & Leave Details -----");
        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Days Present: " + daysPresent);
        System.out.println("Leaves Taken: " + leavesTaken);
        System.out.println("Days Absent: " + daysAbsent);
        System.out.printf("Attendance Percentage: %.2f%%\n", attendancePercentage);
    }

    // ======= Method to Generate Payslip =======
    public void generatePayslip() {
        System.out.println("Employee Payslip");
        System.out.println("Employee Name     : " + name);
        System.out.println("Designation       : " + designation);
        System.out.println("Department        : " + department);
        System.out.println("Joining Date      : " + joiningDate);
        System.out.println("-----------------------------------------");
        System.out.println("Basic Salary      : " + basicSalary);
        System.out.println("HRA               : " + hra);
        System.out.println("Other Allowances  : " + otherAllowance);
        System.out.println("Deductions        : " + deductions);
        System.out.println("-----------------------------------------");
        System.out.println("Net Salary        : " + netSalary);
        System.out.println("-----------------------------------------");
        System.out.println("Working Days      : " + totalWorkingDays);
        System.out.println("Present Days      : " + daysPresent);
        System.out.println("Leaves Taken      : " + leavesTaken);
        System.out.println("Days Absent       : " + daysAbsent);
        System.out.printf("Attendance %%: %.2f%%\n", attendancePercentage);
        System.out.println("End of Payslip");
    }
}



