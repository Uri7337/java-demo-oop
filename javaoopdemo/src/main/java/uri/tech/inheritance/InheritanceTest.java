package uri.tech.inheritance;

import uri.tech.inheritance2.Vehicle;

class Car extends Vehicle{

}

public class InheritanceTest {
    public static void main(String[] args) {
        System.out.println("Hi I am InheritanceTest class");

        Car c = new Car();

        c.honk();

        // brand has protected modifier 
        // won't work - it's not the same package
        //System.out.println(c.brand); 
    }
}
