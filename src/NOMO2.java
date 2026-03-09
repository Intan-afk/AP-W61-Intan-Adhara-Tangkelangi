public class NOMO2  {
public static void main(String[] args) throws Exception {
Vehicle v1 = new Vehicle();
Vehicle v2 = new Car();

v1.move();
v2.move();
}
}

class Vehicle {
void move() {
System.out.println("Vehicle is moving");
}
}

class Car extends Vehicle {
@Override
void move() {
System.out.println("Car is moving");
}
}

