import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
Car BMW  = new Car("BMW", "E36" , 1999);
Car AUDI  = new Car("AUDI", "A4B7" , 2009);
Car CORVETTE  = new Car("CORVETTE" , "C7" , 2023);
Car DODGE = new Car("DODGE");
//BMW.info();
//AUDI.info();
//CORVETTE.info();
//DODGE.info();
ElectricCar TESLA = new ElectricCar("Tesla", "S3", 2024, 100);
//TESLA.info();
        List<Car>cars = new ArrayList<>();
        cars.add(BMW);
        cars.add(AUDI);
        cars.add(CORVETTE);
        cars.add(DODGE);
        cars.add(TESLA);
        cars.add(new Car("Toyota","Corolla"));
        //cars.stream()
           //     .sorted(Comparator.comparing(Car::getRokProdukcji))
            //    .forEach(System.out::println);

        String filename = "cars.txt";

  CarFileUtils.saveCarsToFile(cars,filename);
        System.out.println("Cars saved to " + filename);
        CarFileUtils.loadCarsFromFile(filename);
        System.out.println("Cars loaded from " + filename);
        for(Car car4 : cars){
            System.out.println(car4);
        }
String filename2 = ("C:\\Users\\macie\\IdeaProjects\\untitled9\\src\\samochody.txt");
        CarFileUtils.saveCarsFileFromTxt(filename2);
        System.out.println("----");
        System.out.println("----");
        System.out.println("----");
List<Car>cars2 = CarFileUtils.loadCarsFile(filename2);
cars2.stream()
        .sorted(Comparator.comparingInt(Car::getRokProdukcji).reversed())
        .sorted(Comparator.comparing(Car::getMarka).reversed())
        .forEach(System.out::println);

cars2.add(new Car("Toyota","Corolla"));
cars.stream().forEach(car -> System.out.println(car));
    }
}