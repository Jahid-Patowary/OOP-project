import javax.swing.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable, DisplayClass {
    private String courseName;
    private String courseCode;
    private Teacher teacher;
    private List<Student> students;

    public Course(String courseName, String courseCode, Teacher teacher) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.teacher = teacher;
        this.students = new ArrayList<>();
    }

    void addStudent(Student s) {
        if (!students.contains(s)) {
            students.add(s);
        }
    }

    void removeStudent(Student s) {
        students.remove(s);
    }


    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void displayInfo(JTextArea infoArea) {
        StringBuilder info = new StringBuilder();

        info.append("Course: ").append(courseName).append(" (Code: ").append(courseCode).append(")\n");
        info.append("Teacher: ").append(teacher.getName())
                .append(" (ID: ").append(teacher.getId())
                .append(", Dept: ").append(teacher.getDepartment()).append(")\n");


        info.append("Enrolled Students:\n");
        if (students.isEmpty()) {
            info.append("- No students enrolled yet.\n");
        } else {
            for (Student i : students) {
                info.append("- ").append(i.getName()).append(" (ID: ").append(i.getId()).append(")\n");
            }
        }
        info.append("\n");
        infoArea.append(info.toString());
    }

}