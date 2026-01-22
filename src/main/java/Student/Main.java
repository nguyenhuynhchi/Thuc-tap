package Student;

public class Main {
    public static void main(String[] args) {
        StudentProfile student1 = new StudentProfile("Chi", "Nguyen", 2024, 3.5);
        StudentProfile student2 = new StudentProfile("Cong", "Hoang", 2025, 3.0);

        student1.displayStudentProfile();
        student2.displayStudentProfile();

        student1.increaseExpectedYearToGraduate();
        student2.increaseExpectedYearToGraduate();

        System.out.println("After increasing expected year to graduate: ");
        student1.displayStudentProfile();
        student2.displayStudentProfile();
    }
}
