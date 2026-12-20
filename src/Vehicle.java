public abstract class Vehicle {

    protected String brand;
    private int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    private Driver driver; //Driver— тип данных. driver— название поля

//метод назначает водителя уже созданному автомобилю
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

//метод чтобы вывести инфо о водителе
    public void showDriverInfo() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned");
        }
    }
}


