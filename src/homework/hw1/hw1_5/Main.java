package homework.hw1.hw1_5;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2020, "white", 1.6, 132, 18500.0);
        System.out.println(car);
        car.setColor("red");
        System.out.println(car.getBrand() + " " + car.getModel() + " is now " + car.getColor());
    }
}
