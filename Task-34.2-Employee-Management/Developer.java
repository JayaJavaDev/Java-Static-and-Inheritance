class Developer extends Employee {

    // Developer Variables
    private String programmingLanguage;
    private String projectName;

    // Setter Method
    public void setDeveloperDetails(String programmingLanguage, String projectName) {

        this.programmingLanguage = programmingLanguage;
        this.projectName = projectName;
    }

    // Display Developer Details
    public void displayDeveloperDetails() {

        // Reusing Parent Class Method
        displayEmployeeDetails();

        System.out.println("Language: " + programmingLanguage);
        System.out.println("Project: " + projectName);
    }
}
