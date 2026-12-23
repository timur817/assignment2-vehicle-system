public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 4);

        Driver driver1 = new Driver("Timur", "KZ-104829");
        Driver driver2 = new Driver("Nurdaulet", "KZ-209341");

        car.setDriver(driver1);
        bike.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, bike, truck};

        for (Vehicle v : vehicles) {
            System.out.println("----------------------");
            v.startEngine();
            v.displayInfo();
            v.displayDriver();
            v.stopEngine();
        }
    }
}