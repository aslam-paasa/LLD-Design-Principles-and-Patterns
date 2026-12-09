import java.util.ArrayList;
import java.util.List;

/**
 * Association:
 * - "Knows" relationship.
 * - Two classes know about each other and work together, but neither owns the other.
 * - Both objects are created separately and can exist independently.
 *
 * Example:
 *
 *       Teacher <------> Student
 *           *                *
 *
 * - Arrows on both ends represent bidirectional association.
 *   Teacher knows Students, and Students know Teachers.
 * - * on both ends represents many-to-many association.
 * - One Teacher can teach many Students, and one Student can learn from many Teachers.
 */

/**
 * Question:
 * - A Doctor treats many Patients, and a Patient can visit many Doctors.
 * - Neither creates the other.
 * - Association, Aggregation or Composition?
 *
 * Answer:
 * - Association.
 * - Doctor doesn't create Patient, and Patient doesn't create Doctor.
 * - Doctor knows Patients, and Patients know Doctors.
 * - Both can exist independently.
 */

class Student {
    String name;
    List<Teacher> teachers = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    void addTeacher(Teacher teacher) {
        if (!teachers.contains(teacher)) {
            teachers.add(teacher);
            teacher.addStudent(this);
        }
    }
}

class Teacher {
    String name;
    List<Student> students = new ArrayList<>();

    Teacher(String name) {
        this.name = name;
    }

    void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.addTeacher(this);
        }
    }

    void teach(Student student) {
        System.out.println(name + " teaches " + student.name);
    }
}

public class Main {
    public static void main(String[] args) {

        /* Both objects are created independently */
        Teacher t1 = new Teacher("Ahmed");
        Teacher t2 = new Teacher("John");

        Student s1 = new Student("Rahul");
        Student s2 = new Student("Amit");
        Student s3 = new Student("Aditi")

        /* Many-to-Many Association: Teachers can have Students */
        t1.addStudent(s1);
        t1.addStudent(s2);
        t2.addStudent(s1);
        t2.addStudent(s3);

        /* Teacher knows Students */
        System.out.println("Students of " + t1.name + ":");
        for (Student student : t1.students) {
            System.out.println(student.name);
        }

        /* Student knows Teachers */
        System.out.println("\nTeachers of " + s1.name + ":");
        for (Teacher teacher : s1.teachers) {
            System.out.println(teacher.name);
        }
    }
}