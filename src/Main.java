public class Main {
    public static void main(String[] args) {

        Car c1 = new Car("Toyota", 2023, 4, "Petrol");
        Motorcycle m1 = new Motorcycle("Honda", 2022, false);
        Truck t1 = new Truck("Volvo", 2021, 15.5, 3);

        Driver d1 = new Driver("Alikhan", "KZ123456");
        Driver d2 = new Driver("Askar", "KZ654321");
        Driver d3= new Driver("Zhanerke","KZ789456");

        c1.setDriver(d3);
        m1.setDriver(d1);
        t1.setDriver(d2);

        Vehicle[] vehicles = {c1, m1, t1}; //Polymorphism(хотя классы разные храним вмесет тк все они наследуются от Vehicle)

        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            vehicles[i].showDriverInfo();

            System.out.println("     ");
        }
    }
}
