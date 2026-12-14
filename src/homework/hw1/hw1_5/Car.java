package homework.hw1.hw1_5;

public class Car {
    private String brand;
    private String model;
    private int year;
    private String color;
    private double engineVolume;
    private int horsePower;
    private double price;

    public Car() {
    }

    public Car(String brand, String model, int year, String color,
               double engineVolume, int horsePower, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.engineVolume = engineVolume;
        this.horsePower = horsePower;
        this.price = price;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getEngineVolume() { return engineVolume; }
    public void setEngineVolume(double engineVolume) { this.engineVolume = engineVolume; }

    public int getHorsePower() { return horsePower; }
    public void setHorsePower(int horsePower) { this.horsePower = horsePower; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", engineVolume=" + engineVolume +
                ", horsePower=" + horsePower +
                ", price=" + price +
                '}';
    }
}
