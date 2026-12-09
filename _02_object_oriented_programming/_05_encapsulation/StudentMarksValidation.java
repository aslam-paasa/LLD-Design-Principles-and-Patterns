/**
 * Example: Student Marks - Control the Allowed Range
 * -  Data Hiding + Control Access
*/

class Student {
    private int marks;

    /* Setter - setMarks validates 0 to 100 */
    public void setMarks(int marks) {
        if(marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    };

    /* Getter */
    public int getMarks() {
        return marks;
    };
}

public class StudentMarksValidation {
    public static void main(String[] args) {
        Student s1 = new Student();

        // s1.marks = 100;
        // s1.marks = -200;

        s1.setMarks(80);
        System.out.println(s1.getMarks());
    }
}
