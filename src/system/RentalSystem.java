package system;

import models.Car;
import models.Customer;
import models.Rental;

import java.util.*;

public class RentalSystem {

    private List<Car> cars;
    private List <Customer> customers;
    private List <Rental> rentals;

    public RentalSystem(){
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    public void addCar(Car newCar){
        cars.add(newCar);
    }

    public void addCustomer(Customer customer){
        customers.add(customer);
    }

    public void rentCar(Car car , Customer customer , int days){
        if(car.isAvailable()){
            car.markAsRented();
            rentals.add(new Rental(car , customer ,days));
        }
        else {
            System.out.println("Selected car is not available for rent. ");
        }
    }

    public void returnCar(Car car){
        Rental rentalToRemove = null;
        for(Rental rt : rentals){
            if(rt.getCar() == car){
                rentalToRemove = rt;
                break;
            }
        }
        if(rentalToRemove != null){
            rentals.remove(rentalToRemove);
            car.returnCar();
        }
        else {
            System.out.println("Car was not rented");
        }
    }

    public void menu(){
        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("============== CAR RENTAL SYSTEM ==============");
            System.out.println("1. 🚗 Rent a Car");
            System.out.println("2. 🔁 Return a Rented Car");
            System.out.println("3. ❌ Exit");
            System.out.println("===============================================");
            System.out.println("Enter your choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1){
                System.out.println("\n ----- Renting a Car -----");
                System.out.println("Please enter your full name: ");
                String customerName = sc.nextLine();

                System.out.println("\n Available Cars: ");
                for(Car car : cars){
                    if(car.isAvailable()){
                        System.out.println(car.getCarId() + " - " + car.getCarBrand() + " - " + car.getCarModel() + " - ₹" + car.getRentPerDay() + "/day");
                    }
                }

                System.out.println("\n Enter the Car ID you want to rent: ");
                String carId = sc.nextLine();

                System.out.println("Enter the number of days for rental: ");
                int days = sc.nextInt();
                sc.nextLine();

                Customer newCustomer = new Customer("CUS"+(customers.size()+1) , customerName);
                customers.add(newCustomer);

                Car selectedCar = null ;
                for(Car car : cars){
                    if(car.getCarId().equals(carId) && car.isAvailable()){
                        selectedCar = car;
                        break;
                    }
                }

                if(selectedCar!=null){
                    double totalRentPrice = selectedCar.calculatePrice(days);
                    System.out.println("\n------ 📋 RENTAL SUMMARY ------");
                    System.out.println("Customer ID : " + newCustomer.getCustomerId());
                    System.out.println("Customer Name : " + newCustomer.getCustomerName());
                    System.out.println("Selected car : " + selectedCar.getCarBrand() + " " + selectedCar.getCarModel());
                    System.out.println("Rental period : " + days);
                    System.out.println("Total Bill    : ₹" + totalRentPrice);
                    System.out.println("------------------------------");

                    System.out.println("\n Confirm Rental (Y/N): ");
                    String confirmation = sc.nextLine();

                    if(confirmation.equalsIgnoreCase("Y")){
                        rentCar(selectedCar , newCustomer , days);
                        System.out.println("\n✅ Car has been rented successfully.\n🚘 Enjoy your ride! Stay safe. ❤️\n");
                    }
                    else {
                        System.out.println("Car rental cancelled \n");
                    }
                }
                else {
                    System.out.println("\n Invalid car selection or car not available for rent \n");
                }
            }
            else if(choice == 2){
                System.out.println(" \n -----Return a car -----");
                System.out.println("Enter the ID of the car to be returned: ");
                String carId = sc.nextLine();

                Car carToReturn = null;
                for(Car car : cars){
                    if(car.getCarId().equals(carId) && !car.isAvailable()){
                        carToReturn = car;
                        break;
                    }
                }
                if(carToReturn!= null){
                    Customer customer = null;
                    for(Rental rental : rentals){
                        if(rental.getCar() == carToReturn){
                            customer = rental.getCustomer();
                            break;
                        }
                    }

                    if(customer != null){
                        returnCar(carToReturn);
                        System.out.println("\nCar with ID " + carId + " returned successfully.\nThank You " + customer.getCustomerName() + " for using our services 😊\n" );
                    }
                    else {
                        System.out.println("Car was not found or Incorrect rental information.");
                    }
                }
                else{
                    System.out.println("Invalid Car ID or car is not rented.");
                }
            }
            else if(choice == 3){
                System.out.println("👋 Thank you for using Car Rental Services. Have a safe journey!");
                break;
            }
            else {
                System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}
