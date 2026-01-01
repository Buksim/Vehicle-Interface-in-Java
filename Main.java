// Creating a Interface
interface Vehicle {
    // All are the Abstract Methods.
    void changeGear(int a);
    void speedUp(int a);
    void applyBrakes(int a);
}
// We Use Keyword Implements to Inherit the Interface
class Bicycle implements Vehicle {

    int Speed;
    int Gear;

    // To Change Gear
    @Override
    public void changeGear(int newGear) {
        Gear = newGear;
    }

    // To Increase Speed
    @Override
    public void speedUp(int increment) {
        Speed = Speed + increment;
    }

    // To Decrease Speed
    @Override
    public void applyBrakes(int decrement) {
        Speed = Speed - decrement;
    }

    public void printStates() {
        System.out.println("Speed: " + Speed + " Gear: " + Gear);
    }
}

class Car implements Vehicle {

    int Speed;
    int Gear;

    // To Change Gear
    @Override
    public void changeGear(int newGear) {
        Gear = newGear;
    }

    // To Increase Speed
    @Override
    public void speedUp(int increment) {
        Speed = Speed + increment;
    }

    // To Decrease Speed
    @Override
    public void applyBrakes(int decrement) {
        Speed = Speed - decrement;
    }

    public void printStates() {
        System.out.println("Speed: " + Speed + " Gear: " + Gear);
    }

}
class Main {
    public static void main(String[] args) {

        // Creating and Inatance of Bicycle
        // doing some Operations
        Bicycle Bicycle = new Bicycle();
        Bicycle.changeGear(2);
        Bicycle.speedUp(3);
        Bicycle.applyBrakes(1);

        System.out.println("Bicycle Present State :");
        Bicycle.printStates();

        // Creating and Inatance of the Car
        Car Car = new Car();
        Car.changeGear(1);
        Car.speedUp(4);
        Car.applyBrakes(3);

        System.out.println("Car Present State :");
        Car.printStates();
    }

}