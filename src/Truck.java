public class Truck extends Vehicle {

    private double capacity;  //грузоподъёмность
    private int numAxes;      //количество осей

    //конуструктор
    public Truck(String brand, int year, double capacity, int numAxes){
        super(brand,year);
        this.capacity=capacity;
        this.numAxes=numAxes;
    }
    @Override
    public void startEngine(){
        System.out.println(brand + "motorcycle engine started");
    }

    @Override
    public void stopEngine(){
        System.out.println(brand+"motorcycle engine stopped");
    }


}
