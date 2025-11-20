package uri.tech.inheritance2;

class Car extends Vehicle{


    public static void main(String[] args) {
        System.out.println("Hi I am Car class");

        Car c = new Car();

        c.honk();

        System.out.println(c.brand);
    }
}

public class Vehicle {
    protected String brand = "Ford";

    public void honk(){
        System.out.println("Tuut,tuut");
    }
}
