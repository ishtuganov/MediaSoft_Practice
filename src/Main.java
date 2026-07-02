package src;

import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();

        CarDealership dealership = new CarDealership();
        dealership.start();
    }

    public static void task1() {
        int[] years = new int[50];
        Random random = new Random();

        for (int i = 0; i < years.length; i++) {
            years[i] = random.nextInt(26) + 2000;
        }

        System.out.println("Машины после 2015 года:");
        for (int year : years) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }

        int currentYear = Year.now().getValue();
        double totalAge = 0;
        for (int year : years) {
            totalAge += (currentYear - year);
        }
        System.out.println("\nСредний возраст: " + (totalAge / years.length) + " лет");
    }

    public static void task2() {
        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model S", "Audi A4",
                "BMW X5", "Tesla Model 3", "Toyota Camry", "Mercedes C-Class",
                "Tesla Model X", "Audi A4", "Honda Civic", "Tesla Roadster"
        ));

        Set<String> uniqueModels = models.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toCollection(LinkedHashSet::new));

        System.out.println("Уникальные модели: " + uniqueModels);

        List<String> replaced = models.stream()
                .map(m -> m.contains("Tesla") ? "ELECTRO_CAR" : m)
                .collect(Collectors.toList());

        System.out.println("После замены: " + replaced);
    }

    public static void task3() {
        Set<Car> carSet = new HashSet<>();
        carSet.add(new Car("VIN001", "Toyota Camry", "Toyota", 2020, 45000, 25000));
        carSet.add(new Car("VIN002", "BMW X5", "BMW", 2019, 60000, 45000));
        carSet.add(new Car("VIN003", "Tesla Model S", "Tesla", 2022, 15000, 80000));
        carSet.add(new Car("VIN001", "Toyota Camry", "Toyota", 2020, 45000, 25000));
        carSet.add(new Car("VIN002", "BMW X5", "BMW", 2019, 65000, 44000));

        System.out.println("Машин в HashSet: " + carSet.size());
        carSet.forEach(System.out::println);

        List<Car> sorted = new ArrayList<>(carSet);
        Collections.sort(sorted);
        System.out.println("\nОтсортированы по году:");
        sorted.forEach(System.out::println);
    }

    public static void task4() {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("VIN100", "Toyota Camry", "Toyota", 2020, 45000, 25000));
        cars.add(new Car("VIN101", "BMW X5", "BMW", 2021, 30000, 55000));
        cars.add(new Car("VIN102", "Tesla Model 3", "Tesla", 2022, 15000, 45000));
        cars.add(new Car("VIN103", "Audi A4", "Audi", 2019, 70000, 30000));
        cars.add(new Car("VIN104", "Honda Civic", "Honda", 2021, 25000, 22000));
        cars.add(new Car("VIN105", "Mercedes E-Class", "Mercedes", 2023, 5000, 65000));
        cars.add(new Car("VIN106", "BMW 3 Series", "BMW", 2022, 35000, 42000));

        List<Car> lowMileage = cars.stream()
                .filter(c -> c.getMileage() < 50000)
                .collect(Collectors.toList());
        System.out.println("Пробег < 50000: " + lowMileage.size() + " машин");

        List<Car> byPrice = cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .collect(Collectors.toList());
        System.out.println("\nПо цене (убывание):");
        byPrice.forEach(System.out::println);

        List<Car> top3 = cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("\nТоп-3 дорогих:");
        top3.forEach(System.out::println);

        double avgMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.println("\nСредний пробег: " + avgMileage + " км");

        Map<String, List<Car>> byManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        System.out.println("\nПо производителям:");
        byManufacturer.forEach((k, v) -> System.out.println(k + ": " + v.size()));
    }
}
