public abstract class Vehicle{
    protected String brand;
    protected int speed;
    protected int year;
    protected int numberOfWheels;

    //constructor
    public Vehicle(String brand, int speed, int year, int numberOfWheels){
        this.brand = brand;
        this.speed= speed;
        this.year = year;
        this.numberOfWheels = numberOfWheels;
    }


    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    public void displayInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Year: " + year);
        System.out.println("Number of Wheels: " + numberOfWheels);
    }
}


