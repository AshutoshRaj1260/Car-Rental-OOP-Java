import java.util.*;

import models.Car;
import system.RentalSystem;

public class Main {
    public static void main(String[] args) {

        RentalSystem system = new RentalSystem();

        Car car1 = new Car("C001", "Mahindra", "Thar", 2000);
        Car car2 = new Car("C002", "Tata", "Nano", 600);
        Car car3 = new Car("C003", "Mahindra", "XUV 700", 1600);
        Car car4 = new Car("C004", "Mahindra", "BE 6E", 2700);
        Car car5 = new Car("C005", "Hyundai", "Creta", 1200);
        Car car6 = new Car("C006", "Hyundai", "Verna", 2200);

        system.addCar(car1);
        system.addCar(car2);
        system.addCar(car3);
        system.addCar(car4);
        system.addCar(car5);
        system.addCar(car6);

        system.menu();
    }
}