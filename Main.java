class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }
}

class Student extends Person {
    private double gpa;

    public Student(String name, double gpa) {
        super(name);
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    public void learn() {
        System.out.println(getName() + " is learning Java (GPA: " + gpa + ").");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating fast food between classes.");
    }
}


class Engine {
    private String type;

    public Engine(String type) {
        this.type = type;
    }

    public void start() {
        System.out.println("Engine (" + type + ") started.");
    }
}

class Driver {
    private String name;

    public Driver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Car {
    private final Engine engine;
    private Driver driver;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void move() {
        engine.start();
        if (driver != null) {
            System.out.println("Driver " + driver.getName() + " is driving the car.");
        } else {
            System.out.println("The car has no driver.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Student student = new Student("Arystan", 3.5);
        student.eat();
        student.learn();

        System.out.println("---");

        Engine engine = new Engine("V6");
        Driver driver = new Driver("Mike");

        Car car = new Car(engine);
        car.setDriver(driver);
        car.move();
    }
}
