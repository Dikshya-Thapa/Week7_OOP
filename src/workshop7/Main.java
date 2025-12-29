package workshop7;

public class Main {
    public static void main(String[] args) {

        Student student = new Student("Ram", 20);

        int marks = 75;
        String grade = GradeCalculator.calculateGrade(marks);

        System.out.println("Student Name: " + student.getName());
        System.out.println("Student Age: " + student.getAge());
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}
