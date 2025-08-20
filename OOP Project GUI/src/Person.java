import java.io.Serializable;

public abstract class Person implements Serializable {

    protected String name;
    protected String id;

    public void setDetails(String name, String id) {
        this.name = name;
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    //public abstract void showInfo();
}