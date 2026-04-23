public class SportsCar extends Vehicle implements Automobile {
    
    public SportsCar(String brand, int year) {
        super(brand, 0, year, 4);
    }
    
    @Override
    public void accelerate() {
        speed = speed + 25;
        System.out.println(brand + " sports car speed: " + speed);
    }
    
    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " sports car stopped");
        }
    
    @Override
    public void gas() {
        speed = speed + 20;
        System.out.println(brand + " sports car applied gas: " + speed);
    }
    
    @Override
    public void turnLeft() {
        System.out.println(brand + " sports car turning left fast");
    }
    
    @Override
    public void turnRight() {

    System.out.println(brand + " sports car turning right fast");
    }
    
    @Override
    public void honk() {
        System.out.println(brand + " sports car: LOUD HONK!");
    }

    @Override
public void useHeadLights() {
    System.out.println(brand + " sports car headlights on");
}
}
