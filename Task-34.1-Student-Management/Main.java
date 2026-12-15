public class Main {

    public static void main(String[] args) {

        // Creating Three Student Objects
        Student student1 = new Student(101, "Arun", "Java Full Stack");

        Student student2 = new Student(102, "Priya", "Python Full Stack");

        Student student3 = new Student(103, "Karthik", "MERN Stack");

        // Display Student Details
        student1.displayStudentDetails();
        student2.displayStudentDetails();
        student3.displayStudentDetails();

        System.out.println();

        // Display Total Students
        Student.displayTotalStudents();

        // Update Institute Name
        Student.instituteName = "Bala Labs Academy";

        System.out.println();
        System.out.println("After Updating Institute Name:");

        // Display Updated Details
        student1.displayStudentDetails();
        student2.displayStudentDetails();
        student3.displayStudentDetails();

        // Anonymous Object
        System.out.println();
        System.out.println("Anonymous Object:");

        new Student(104, "Divya", "Java Full Stack")
                .displayStudentDetails();

        // Display Final Students Count
        System.out.println();
        Student.displayTotalStudents();
    }
}
