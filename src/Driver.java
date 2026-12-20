public class Driver {
    private String name;
    private String licenseNumber;
//констуктор::
    public Driver(String name, String licenseNumber){
        this.name=name;
        this.licenseNumber=licenseNumber;
    }

    public void displayDriverInfo(){
        System.out.println("Drivername:"+name);
        System.out.println("license number:"+licenseNumber);
    }
}
