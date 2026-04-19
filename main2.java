interface Vehicle{
    void changeGear(int a);
    void speedUp(int a);
    void applyBrakes(int a);
}

class Bicycle implements Vehicle {

    int speed = 3;
    int gear = 1;

    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed = speed + increment;
    }
    
    @Override
    public void applyBrakes(int decrement) {
    speed = speed - decrement;
    }
    public void printStates() {
        System.out.println("speed: " + speed + " gear: " + gear);
    }
}


class car implements Vehicle {

    int speed = 3;
    int gear = 1;

    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed = speed + increment;
    }
    
    @Override
    public void applyBrakes(int decrement) {
    speed = speed - decrement;
    }
    public void printStates() {
        System.out.println("speed: " + speed + " gear: " + gear);
    }
}

class Main {
    public static void main(String[] args) {

        Bicycle bicycle = new Bicycle();
        bicycle.changeGear(4);
        bicycle.speedUp(2);
        bicycle.applyBrakes(2);

        System.out.println("Bicycle present state :");
        bicycle.printStates();

        car car = new car();
        car.changeGear(2);
        car.speedUp(3);
        car.applyBrakes(2);

        System.out.println("Car present state :");
        car.printStates();
    }
}
     


