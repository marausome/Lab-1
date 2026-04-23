public class Bus extends Vehicle {
    public Bus (String brand, int year){
         super ( brand, 0 , year, 6);
    }

    @Override
     public void accelerate() {
        speed = speed + 5;
        System.out.println(brand + " bus speed: " + speed);
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " bus stopped");
    }
    
    @Override
    public void gas() {
        speed = speed + 8;
        System.out.println(brand + " bus applied gas: " + speed);
    }
}
