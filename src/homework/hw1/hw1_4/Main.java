package homework.hw1.hw1_4;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Rex", "German Shepherd", 3, 32.5, "black-tan", true);
        System.out.println(dog);
        dog.setAge(4);
        System.out.println(dog.getName() + " is now " + dog.getAge() + " years old");
    }
}
