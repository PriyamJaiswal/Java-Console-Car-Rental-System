package Car_Rental_System;

class Car {

    private final String carId;
    private final String brand;
    private final String model;
    private final double basePriceForDay;
    private boolean isAvailable;


     public Car(String carId, String brand, String model, double basePriceForDay) {
         this.carId = carId;
         this.brand = brand;
         this.model = model;
         this.basePriceForDay = basePriceForDay;
         this.isAvailable = true;
     }


     public String getCarId() {
         return carId;
     }

     public String getBrand() {
         return brand;
     }

     public String getModel() {
         return model;
     }

     public double calculatePrice(int rentalDays) {
         return basePriceForDay * rentalDays;
     }

     public boolean isAvailable() {
         return isAvailable;
     }

     public void rent() {
         isAvailable = false;
     }

     public void returnCar() {
         isAvailable = true;
     }


 }
