package Student;

public class StudentProfile {

    String FirstName;
    String LastName;
    int Expacted_year_to_graduate;
    double GPA;

    public StudentProfile(String firstName, String lastName, int expacted_year_to_graduate, double GPA) {
        this.FirstName = firstName;
        this.LastName = lastName;
        this.Expacted_year_to_graduate = expacted_year_to_graduate;
        this.GPA = GPA;
    }

    public void increaseExpectedYearToGraduate() {
        this.Expacted_year_to_graduate ++;
    }

    public void displayStudentProfile() {
        System.out.println("First Name: " + this.FirstName);
        System.out.println("Last Name: " + this.LastName);
        System.out.println("Expected Year to Graduate: " + this.Expacted_year_to_graduate);
        System.out.println("GPA: " + this.GPA);
    }
}
