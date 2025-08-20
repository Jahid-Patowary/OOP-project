import java.io.Serializable;

public class Teacher extends Person implements Serializable {

    private String department;

    public void setTeacherDetails(String name, String id, String department) {
        setDetails(name, id);
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getId() {
        return id;
    }


}