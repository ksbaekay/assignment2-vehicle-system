public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2018, false);
        Truck truck = new Truck("Volvo", 2015, 12.5, 3);


        Driver driver1 = new Driver("Aibek", "KZ12345");
        Driver driver2 = new Driver("Dana", "KZ67890");

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};


        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriverInfo();
            System.out.println();
        }
    }
}