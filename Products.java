class Product {
    private String productName;
    private double price;
    public Product(String productName, double price) {
        this.productName = productName;
        setPrice(price);
    }
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative. Setting to 0.");
            this.price = 0;
        }
    }
    public void printDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }
}
public class Products{
    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 75000);
        p1.printDetails();
        p1.setProductName("Gaming Laptop");
        p1.setPrice(-50000);
        p1.printDetails();
    }
}