import javax.swing.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person implements Serializable, DisplayClass {

    private int age;
    private List<Course> enrolledCourses = new ArrayList<>();

    public void setStuDetails(String name, String id, int age) {
        setDetails(name, id);
        this.age = age;
    }

    void addCourse(Course c) {
        if (!enrolledCourses.contains(c)) {
            enrolledCourses.add(c);
        }
    }

    void removeCourse(Course c) {
        enrolledCourses.remove(c);
    }

    public int getAge() {
        return age;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }


    public void displayInfo(JTextArea infoArea) {
        StringBuilder info = new StringBuilder();
        info.append("Student name: ").append(name).append(", ID: ").append(id).append(", Age: ").append(age);
        info.append("\nEnrolled courses: \n");
        for (Course i : enrolledCourses) {
            info.append("- ").append(i.getCourseName()).append(" (Code: ")
                    .append(i.getCourseCode()).append(", Teacher: ").append(i.getTeacher().getName()).append(")\n");

        }
        infoArea.append(info.toString());
    }

}