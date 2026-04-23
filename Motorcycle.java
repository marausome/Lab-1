public class Motorcycle extends Vehicle {

    public Motorcycle (String brand, int year){
    super(brand, 0, year, 2);

}

 public void accelerate(){
    speed = speed +15;
    System.out.println(brand + " Motorcyle speed: " + speed);

 }

 public void stop(){
    speed = 0;
    System.out.println(brand + " Motorcyle stopped");
 }

 public void gas(){
    speed = speed +10;
    System.out.println(brand + " Motorcyle applied gas: "+ speed);
 }
}
