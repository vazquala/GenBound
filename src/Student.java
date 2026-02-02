import java.util.Objects;

public class Student implements HasId {

    /**
     * id number of this Student instance
     */
    private final int id;
    /**
     * name of this Student instance
     */
    private final String name;

    /**
     *
     * @param id id of the student
     * @param name full name of the student
     */

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int id() {
        return id;
    }

    public String name() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Student) obj;
        return  this.id == that.id &&
                Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
