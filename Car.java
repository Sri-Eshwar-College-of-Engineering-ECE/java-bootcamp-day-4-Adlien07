package carbootcamp;

public class Car {
    String brand;
    double price;

    static String company = "ABC Motors";

    void display() {
        System.out.println("Company: " + company);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.brand = "Toyota";
        c1.price = 1200000;

        Car c2 = new Car();
        c2.brand = "Honda";
        c2.price = 1000000;

        Car c3 = new Car();
        c3.brand = "Hyundai";
        c3.price = 900000;

        c1.display();
        c2.display();
        c3.display();
    }
}