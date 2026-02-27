class Laptops{
    String brand;
    int ram;
    double price;
    Laptops(String brand, int ram, double price) {
        this.brand = brand;
        this.ram = ram;
        this.price = price;
    }
    void displayDetails() {
        System.out.println("Laptop Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Price: ₹" + price);
    }
}
public class Laptop{
    public static void main(String[] args) {
        Laptops laptop1 = new Laptops("HP", 8, 55000);
        laptop1.displayDetails();
    }
}
