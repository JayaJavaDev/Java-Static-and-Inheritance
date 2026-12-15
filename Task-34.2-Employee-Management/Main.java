public class Main {

    public static void main(String[] args) {

        // Employee Object
        Employee employee = new Employee();

        employee.setEmployeeDetails(101, "Arun", 30000);

        System.out.println("Employee Details");

        employee.displayEmployeeDetails();


        // Developer Object
        Developer developer = new Developer();

        developer.setEmployeeDetails(102, "Priya", 50000);

        developer.setDeveloperDetails("Java", "Banking Application");

        System.out.println();

        System.out.println("Developer Details");

        developer.displayDeveloperDetails();


        // Senior Developer Object
        SeniorDeveloper seniorDeveloper = new SeniorDeveloper();

        seniorDeveloper.setEmployeeDetails(103, "Karthik", 80000);

        seniorDeveloper.setDeveloperDetails("Java", "E-Commerce Application");

        seniorDeveloper.setSeniorDeveloperDetails(5, 20000);

        System.out.println();

        System.out.println("Senior Developer Details");

        seniorDeveloper.displaySeniorDeveloperDetails();

    }
}
