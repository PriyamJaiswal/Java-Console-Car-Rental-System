package Car_Rental_System;

public class FinalClass {

    public static void main(String[] args) {
        CarRentalSystem rentalSystem = new CarRentalSystem();

        Car car1 = new Car("C001", "Toyata", "Camry", 80.0);
        Car car2 = new Car("C002", "Audi", "A4", 75.0);
        Car car3 = new Car("C003", "BMW", "3 Series", 108.0);
        Car car4 = new Car("C004", "Mercedes-Benz", "C-Class", 100.0);

        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);
        rentalSystem.addCar(car4);

        rentalSystem.menu();
    }
}
