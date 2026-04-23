public class Sedan extends Vehicle implements Automobile {
    
    public Sedan(String brand, int year) {
        super(brand,  0 ,year, 4); 
    }
    
    // From Vehicle class
    @Override
    public void accelerate() {
        speed = speed + 10;
        System.out.println(brand + " sedan speed: " + speed);
    }
    
    
    public void accelerate(int extraSpeed) {
        speed = speed + extraSpeed;
        System.out.println(brand + " sedan with boost: " + speed);
    }
    
    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " sedan stopped");
    }
    
    @Override
    public void gas() {
        speed = speed + 7;
        System.out.println(brand + " sedan applied gas: " + speed);
    }

    
    @Override
    public void turnLeft() {
        System.out.println(brand + " sedan turning left");
    }
    
    @Override
    public void turnRight() {
        System.out.println(brand + " sedan turning right");
    }
    
    @Override
    public void honk() {
        System.out.println(brand + " sedan: Beep Beep!");
    }

    @Override
public void useHeadLights() {
    System.out.println(brand + " sedan headlights on");
}
}
