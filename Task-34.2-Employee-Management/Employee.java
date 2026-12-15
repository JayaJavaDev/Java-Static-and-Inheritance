class Employee {

    // Private Variables
    private int employeeId;
    private String employeeName;
    private double baseSalary;

    public void setEmployeeDetails(int employeeId, String employeeName, double baseSalary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.baseSalary = baseSalary;
    }

    
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // Display Employee Details
    public void displayEmployeeDetails() {

        System.out.println("ID: " + getEmployeeId());
        System.out.println("Name: " + getEmployeeName());
        System.out.println("Base Salary: " + getBaseSalary());
    }
}
