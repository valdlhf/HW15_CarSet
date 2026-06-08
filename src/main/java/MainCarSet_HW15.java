import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class MainCarSet_HW15 {
    public static void main(String[] args) {
        Car_HW15 c1 = new Car_HW15("Toyota Camry", 1997, 987654321);
        Car_HW15 c2 = new Car_HW15("Honda Civic", 2005,561234789);
        System.out.println(c2.hashCode());
        Car_HW15 c3 = new Car_HW15("Ford Focus", 2010, 234567890);
        Car_HW15 c4 = new Car_HW15("BMW X5", 2018, 345678901);
        Car_HW15 c5 = new Car_HW15("Mercedes C-Class", 2020, 456789012);
        Car_HW15 c6 = new Car_HW15("Audi A4", 2017, 567890123);
        Car_HW15 c7 = new Car_HW15("Volkswagen Golf", 2015, 678901234);
        Car_HW15 c8 = new Car_HW15("Hyundai Elantra", 2021, 789012345);
        Car_HW15 c9 = new Car_HW15("Kia Sportage", 2019, 890123456);
        Car_HW15 c10 = new Car_HW15("Nissan Qashqai", 2016, 901234567);
        Car_HW15 c11 = new Car_HW15("Honda Civic", 2005,561234789);
        System.out.println(c11.hashCode());
        Car_HW15 c12 = new Car_HW15("Honda Civic", 2005,643685432);
        System.out.println(c12.hashCode());

        LinkedHashSet<Car_HW15> lset = new LinkedHashSet<>();
        lset.add(c1);
        lset.add(c2);
        lset.add(c3);
        lset.add(c4);
        lset.add(c5);
        lset.add(c6);
        lset.add(c7);
        lset.add(c8);
        lset.add(c9);
        lset.add(c10);
        lset.add(c11);
        lset.add(c12);

        printCarSet(lset);

        HashSet<Car_HW15> hset = new HashSet<>();
        hset.add(c1);
        hset.add(c2);
        hset.add(c3);
        hset.add(c4);
        hset.add(c5);
        hset.add(c6);
        hset.add(c7);
        hset.add(c8);
        hset.add(c9);
        hset.add(c10);
        hset.add(c11);
        hset.add(c12);

        printCarSet(hset);

        TreeSet <Car_HW15> tset = new TreeSet<>();
        tset.add(c1);
        tset.add(c2);
        tset.add(c3);
        tset.add(c4);
        tset.add(c5);
        tset.add(c6);
        tset.add(c7);
        tset.add(c8);
        tset.add(c9);
        tset.add(c10);
        tset.add(c11);
        tset.add(c12);

        printCarSet(tset);



    }

    private static void printCarSet(Set<Car_HW15> set) {
        for (Car_HW15 c: set){
            System.out.println(c);
        }
        System.out.println("          ");
        System.out.println("*****************************************");
        System.out.println("          ");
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