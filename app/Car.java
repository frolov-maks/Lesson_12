package app;

public class Car {

    // Публічний метод, який викликає внутрішні методи
    public void start() {
        startElectricity();
        startFuelSystem();
        startCommand();
        System.out.println("Автомобіль запущено!");
    }

    // Приватні методи — приховані для зовнішнього використання
    private void startElectricity() {
        System.out.println("Електрика включена...");
    }

    private void startFuelSystem() {
        System.out.println("Система палива готова...");
    }

    private void startCommand() {
        System.out.println("Команди прийняті, двигун стартує...");
    }
}