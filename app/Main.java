package app;

public class Main {
    public static void main(String[] args) {
        // Тестуємо клас Employee
        Employee emp = new Employee(
                "Максим Фролов",
                "SDET",
                "maksym.frolov@email.com",
                "+380667654321",
                30
        );

        emp.printInfo();

        // Тестуємо клас Car
        Car car = new Car();
        car.start();
    }
}