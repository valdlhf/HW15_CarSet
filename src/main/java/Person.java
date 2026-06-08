import java.util.Objects;

public class Person implements Comparable<Person> {

    private String name;
    private int id;
    private double age;

    //generate equals and hash
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id;
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    //toString
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", age=" + age +
                '}';
    }


    // constructor
    public Person(String name, int id, double age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    //getters & setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAge() {
        return age;
    }

    public void setAge(double age) {
        this.age = age;
    }

// это появилось после того как мы добавили implements Comparable<Person>
    @Override
    public int compareTo(Person other) {
        int res = other.name.compareToIgnoreCase(name);//сейчас в обратном аофавитном порядке
        //а если поменять местами other и name то будет в алфавитном порядке
       if (res == 0)
           res = Integer.compare(id,other.id);
        return res;
    }
}
