class Car {
    String brand;
    int year;
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}public class Cars {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.brand = "Toyota";
        c1.year = 2026;
        Car c2 = new Car();
        c2.brand = "MG";
        c2.year = 2024;
        c1.displayDetails();
        c2.displayDetails();
    }
}