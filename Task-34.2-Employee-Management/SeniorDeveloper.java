class SeniorDeveloper extends Developer {

    // Senior Developer Variables
    private int teamSize;
    private double bonus;

    
    public void setSeniorDeveloperDetails(int teamSize, double bonus) {

        this.teamSize = teamSize;
        this.bonus = bonus;
    }

    // Calculate Total Salary
    public double calculateTotalSalary() {

        return getBaseSalary() + bonus;
    }

    // Display Senior Developer Details
    public void displaySeniorDeveloperDetails() {

        // Reusing Inherited Developer Method
        displayDeveloperDetails();

        System.out.println("Team Size: " + teamSize);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}
