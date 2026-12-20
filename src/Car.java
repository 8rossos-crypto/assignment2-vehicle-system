public class Car extends Vehicle {

    private int doors;  //колчесто двереф\й
    private String fuelType; //тип топлива

    public Car(String brand, int year, int doors, String fuelType) { //конструктор
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car engine stopped");
    }
}
