# Car Rental System

A console-based **Car Rental System** built in Java. This project demonstrates core Object-Oriented Programming (OOP) principles such as encapsulation, abstraction, and polymorphism, providing a simple interface for managing car rentals.

## 🚀 Features

- **Rent a Car**: Browse available cars and rent one by specifying the number of days.
- **Return a Car**: return a rented car and calculate the rental duration.
- **Dynamic Pricing**: Calculates total rental cost based on the car's daily base price and rental duration.
- **Menu-Driven Interface**: Easy-to-use console menu for navigation.
- **Data Management**: Uses `ArrayList` to manage cars, customers, and active rentals in memory.

## 🛠️ Technologies Used

- **Language**: Java
- **Concepts**: OOP (Classes, Objects, Inheritance), Collections Framework (ArrayList), Input/Output (Scanner).

## 📂 Project Structure

- `Car.java`: Represents a vehicle with properties like ID, brand, model, and price.
- `Customer.java`: Represents a customer with ID and name.
- `Rental.java`: Links a car and a customer with rental duration.
- `CarRentalSystem.java`: Contains the business logic, including adding cars, processing rentals/returns, and the main menu.
- `FinalClass.java`: The entry point (Main class) containing the `main` method to run the application.

## 🏁 How to Run

1.  **Compile the Project**:
    Ensure you have Java installed. Navigate to the `src` directory and compile the files.
    ```bash
    javac Car_Rental_System/*.java
    ```

2.  **Run the Application**:
    Execute the `FinalClass` to start the program.
    ```bash
    java Car_Rental_System.FinalClass
    ```

## 📝 Usage Example

```text
==== Car Rental System ====

1. Rent a Car
2. Return a Car
3. Exit
Enter your choice: 1
```

## 🔮 Future Improvements

- Add Database connectivity (MySQL/PostgreSQL) for persistent storage.
- Implement a graphical user interface (GUI) using JavaFX or Swing.
- Add authentication for Admin and User roles.
