package software.ulpgc;

public class Student {
    private String name;
    private final double theoryGrade;
    private final double practiceGrade;

    public Student(String name, double theoryGrade, double practiceGrade) {
        this.name = name;
        this.theoryGrade = theoryGrade;
        this.practiceGrade = practiceGrade;
    }

    public String getName() {
        return name;
    }

    // We allow a name change in case the student changed his legal name
    public void setName(String name) {
        this.name = name;
    }

    public double getTheoryGrade() {
        return theoryGrade;
    }

    public double getPracticeGrade() {
        return practiceGrade;
    }

    public boolean approved() {
        return theoryGrade >= 5 && practiceGrade >= 5;
    }
}
