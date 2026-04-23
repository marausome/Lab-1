public class Main {
    public static void main(String[] args) {
        
        System.out.println("===== PART 1: Create Sedan =====");
        Sedan myCar = new Sedan("Honda", 2023);
        myCar.displayInfo();
        
        System.out.println("\n===== PART 2: Method OVERRIDING =====");
        System.out.println("Calling accelerate() from Sedan:");
        myCar.accelerate();
        myCar.accelerate();
        
        System.out.println("\n===== PART 3: Method OVERLOADING =====");
        System.out.println("Calling accelerate() with NO parameter:");
        myCar.accelerate();
        System.out.println("Calling accelerate(50) WITH parameter:");
        myCar.accelerate(50);
        
        System.out.println("\n===== PART 4: Interface Methods =====");
        myCar.turnLeft();
        myCar.turnRight();
        myCar.honk();
        
        System.out.println("\n===== PART 5: Other Vehicle Methods =====");
        myCar.gas();
        myCar.stop();
        
        System.out.println("\n===== PART 6: Different Vehicles =====");
        Motorcycle bike = new Motorcycle("Harley", 2022);
         bike.accelerate();
        
        Bus bus = new Bus("Blue Bird", 2021);
        bus.accelerate();
        
        SportsCar ferrari = new SportsCar("Ferrari", 2024);
        ferrari.accelerate();
    }
}
