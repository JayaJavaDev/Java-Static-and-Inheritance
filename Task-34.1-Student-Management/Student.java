class Student {

    // Instance Variables
    private int studentId;
    private String studentName;
    private String courseName;

    // Static Variables
    static String instituteName = "Bala Labs";
    static int totalStudents = 0;

    static {
        System.out.println("Student Management System Initialized");
    }

    // Parameterized Constructor
    Student(int studentId, String studentName, String courseName) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.courseName = courseName;

        totalStudents++;
    }

    // Static Method
    static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }

    // Instance Method
    void displayStudentDetails() {

        System.out.println();
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + studentName);
        System.out.println("Course: " + courseName);
        System.out.println("Institute: " + instituteName);
    }
}
