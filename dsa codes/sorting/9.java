class Vehicle {
    String make, model, fuel;
    int year;
    Vehicle(String make, String model, int year, String fuel) {
        this.make = make; this.model = model; this.year = year; this.fuel = fuel;
    }
    double fuelEfficiency() { return 0; }
    double distance(double hours, double speed) { return hours * speed; }
    int maxSpeed() { return 120; }
}
class Truck extends Vehicle {
    Truck(String a, String b, int y, String f) { super(a,b,y,f); }
    double fuelEfficiency() { return 8; }
    int maxSpeed() { return 100; }
}
class CarV extends Vehicle {
    CarV(String a, String b, int y, String f) { super(a,b,y,f); }
    double fuelEfficiency() { return 15; }
    int maxSpeed() { return 180; }
}
class Motorcycle extends Vehicle {
    Motorcycle(String a, String b, int y, String f) { super(a,b,y,f); }
    double fuelEfficiency() { return 40; }
    int maxSpeed() { return 200; }
}
public class Main9 {
    public static void main(String[] args) {
        Truck t = new Truck("Volvo","T1",2010,"Diesel");
        CarV c = new CarV("Honda","Civic",2018,"Petrol");
        Motorcycle m = new Motorcycle("Yamaha","R15",2020,"Petrol");
        System.out.println(t.fuelEfficiency() + " " + c.fuelEfficiency() + " " + m.fuelEfficiency());
        System.out.println(t.maxSpeed() + " " + c.maxSpeed() + " " + m.maxSpeed());
    }
}
