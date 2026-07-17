
import java.time.Year;

public class Student extends Person {

    //atribute
    private String studentCode;
    private String school;
    private int startYear;
    private Double gpa;
    private AcademicAbility ability;
    //gpa
    public static final double MIN_GPA = 0.0;
    public static final double MAX_GPA = 10.0;
    //nam hoc
    public static final int MIN_YEAR_SCHOOL = 1900;
    public static final int MAX_YEAR_SCHOOL = Year.now().getValue();
    //id
    public static final int MAX_LENGTH_ID = 10;
    //ten truong
    public static final int MIN_LENGTH_SCHOOL = 0;
    public static final int MAX_LENGTH_SCHOOL = 200;

    public Student(String name, String dob, String address, double height, double weight,
            String studentCode, String school, int startYear, double gpa) {
        super(name, dob, address, height, weight);
        this.studentCode = studentCode;
        this.school = school;
        this.startYear = startYear;
        this.gpa = gpa;
        updateAbility();
    }

    public Student(int id, String name, String dob, String address, double height, double weight,
            String studentCode, String school, int startYear, double gpa) {
        super(id, name, dob, address, height, weight);
        this.studentCode = studentCode;
        this.school = school;
        this.startYear = startYear;
        this.gpa = gpa;
        updateAbility();
    }

    private void updateAbility() {
        if (gpa < 3.0) {
            this.ability = AcademicAbility.KEM;
        } else if (gpa < 5.0) {
            this.ability = AcademicAbility.YEU;
        } else if (gpa < 6.5) {
            this.ability = AcademicAbility.TRUNG_BINH;
        } else if (gpa < 8.0) {
            this.ability = AcademicAbility.KHA;
        } else if (gpa < 9.0) {
            this.ability = AcademicAbility.GIOI;
        } else {
            this.ability = AcademicAbility.XUAT_SAC;
        }
    }

    @Override
    public String toString() {
        return String.format(
                "%s | %-8s | %-10s | %-4d | %-4.1f | %s",
                super.toString(), studentCode, school, startYear, gpa, ability.getValue()
        );
    }

    public String getstudentCode() {
        return studentCode;
    }

    public String getSchool() {
        return school;
    }

    public int getStartYear() {
        return startYear;
    }

    public double getGpa() {
        return gpa;
    }

    public AcademicAbility getAbility() {
        return ability;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
        updateAbility();
    }

    public void setstudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public void setStartYear(int startYear) {
        this.startYear = startYear;
    }

    public void setAbility(AcademicAbility ability) {
        this.ability = ability;
    }
}
