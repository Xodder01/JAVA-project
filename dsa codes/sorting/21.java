abstract class VehicleA {
    abstract void startEngine();
    abstract void stopEngine();
}
class CarA extends VehicleA {
    void startEngine(){ System.out.println("Car engine started"); }
    void stopEngine(){ System.out.println("Car engine stopped"); }
}
class MotorcycleA extends VehicleA {
    void startEngine(){ System.out.println("Motorcycle engine started"); }
    void stopEngine(){ System.out.println("Motorcycle engine stopped"); }
}
public class Main21 {
    public static void main(String[] args) {
        new CarA().startEngine();
        new CarA().stopEngine();
        new MotorcycleA().startEngine();
    }
}
