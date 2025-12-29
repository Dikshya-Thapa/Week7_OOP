package workshop7;

public class GradeCalculator {

    public static String calculateGrade(int marks) {
        if (marks >= 80) {
            return "A";
        } else if (marks >= 60) {
            return "B";
        } else if (marks >= 40) {
            return "C";
        } else {
            return "Fail";
        }
    }
}

