import java.util.Objects;

public class Car_HW15 implements Comparable <Car_HW15> {

    private String model;
    private int year;
    private int regNumber;


    //generate equals and hash // я выбрала только по regNumber
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car_HW15 carHw15 = (Car_HW15) o;
        return regNumber == carHw15.regNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(regNumber);
    }


    //toString

    @Override
    public String toString() {
        return "Car_HW15{" +
                "model='" + model + '\'' +
                ", year=" + year +
                ", regNumber=" + regNumber +
                '}';
    }


    // constructor
    public Car_HW15(String model, int year, int regNumber) {
        this.model = model;
        this.year = year;
        this.regNumber = regNumber;
    }

    //getters & setters
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getRegNumber() {
        return regNumber;
    }

    public void setRegNumber(int regNumber) {
        this.regNumber = regNumber;
    }

    // это появилось после того как мы добавили implements Comparable <...>
    @Override
    public int compareTo(Car_HW15 other) {
        int res = other.model.compareToIgnoreCase(model);
        if (res == 0)
            res = Integer.compare(regNumber, other.regNumber);
        return res;
    }

}
/*
homework 15
1.
Car
            -------
model(String)
year(int)
regNumber(int)

MainSetCars
            1.Create HashSet<Car> and TreeSet<Car>
            2.write method printCarSet()


 */