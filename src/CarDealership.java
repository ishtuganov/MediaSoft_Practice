package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CarDealership {
    private List<Car> cars;
    private Scanner scanner;

    public CarDealership() {
        cars = new ArrayList<>();
        scanner = new Scanner(System.in);

        cars.add(new Car("VIN200", "Toyota RAV4", "Toyota", 2022, 30000, 35000, CarType.SUV));
        cars.add(new Car("VIN201", "Tesla Model 3", "Tesla", 2023, 10000, 45000, CarType.ELECTRIC));
        cars.add(new Car("VIN202", "BMW X5", "BMW", 2021, 45000, 55000, CarType.SUV));
        cars.add(new Car("VIN203", "Honda Civic", "Honda", 2019, 60000, 22000, CarType.SEDAN));
        cars.add(new Car("VIN204", "Tesla Model Y", "Tesla", 2023, 5000, 52000, CarType.ELECTRIC));
        cars.add(new Car("VIN205", "Mercedes GLE", "Mercedes", 2020, 55000, 60000, CarType.SUV));
        cars.add(new Car("VIN206", "Ford Mustang", "Ford", 2018, 70000, 40000, CarType.SPORTS));
    }

    public boolean addCar(Car car) {
        for (Car c : cars) {
            if (c.getVin().equals(car.getVin())) {
                System.out.println("VIN " + car.getVin() + " уже существует");
                return false;
            }
        }
        cars.add(car);
        System.out.println("Добавлено: " + car);
        return true;
    }

    public void showByManufacturer(String manufacturer) {
        List<Car> found = cars.stream()
                .filter(c -> c.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
        System.out.println("Найдено " + found.size() + " машин " + manufacturer);
        found.forEach(System.out::println);
    }

    public void averagePriceByType(CarType type) {
        double avg = cars.stream()
                .filter(c -> c.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0);
        System.out.println("Средняя цена " + type + ": $" + String.format("%.2f", avg));
    }

    public List<Car> getSortedByYear() {
        return cars.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public void showStats() {
        Map<CarType, Long> countByType = cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));

        System.out.println("Количество по типам:");
        countByType.forEach((type, count) -> System.out.println(type + ": " + count));

        Car oldest = cars.stream()
                .min((c1, c2) -> Integer.compare(c1.getYear(), c2.getYear()))
                .orElse(null);

        Car newest = cars.stream()
                .max((c1, c2) -> Integer.compare(c1.getYear(), c2.getYear()))
                .orElse(null);

        System.out.println("Самая старая: " + oldest);
        System.out.println("Самая новая: " + newest);
    }

    public void start() {
        while (true) {
            System.out.println("\n1-Все машины 2-Добавить 3-Поиск 4-Средняя цена 5-Сортировка 6-Статистика 0-Выход");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    cars.forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("VIN: ");
                    String vin = scanner.nextLine();
                    System.out.print("Модель: ");
                    String model = scanner.nextLine();
                    System.out.print("Производитель: ");
                    String manufacturer = scanner.nextLine();
                    System.out.print("Год: ");
                    int year = scanner.nextInt();
                    System.out.print("Пробег: ");
                    int mileage = scanner.nextInt();
                    System.out.print("Цена: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Тип (SEDAN/SUV/ELECTRIC/HATCHBACK/TRUCK/SPORTS): ");
                    CarType type = CarType.valueOf(scanner.nextLine().toUpperCase());
                    addCar(new Car(vin, model, manufacturer, year, mileage, price, type));
                    break;
                case 3:
                    System.out.print("Производитель: ");
                    showByManufacturer(scanner.nextLine());
                    break;
                case 4:
                    System.out.print("Тип: ");
                    averagePriceByType(CarType.valueOf(scanner.nextLine().toUpperCase()));
                    break;
                case 5:
                    getSortedByYear().forEach(System.out::println);
                    break;
                case 6:
                    showStats();
                    break;
                case 0:
                    return;
            }
        }
    }
}
