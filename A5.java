public class Product {

    int productId;
    String productName;

    static int totalProducts = 0;

    public Product(int id, String name) {
        productId = id;
        productName = name;
        totalProducts++;   // increase when object is created
    }

    public void display() {
        System.out.println("Product ID   : " + productId);
        System.out.println("Product Name : " + productName);
        System.out.println("------------------------");
    }

    public static void showTotalProducts() {
        System.out.println("Total Products Created : " + totalProducts);
    }

    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop");
        Product p2 = new Product(102, "Mobile");

        p1.display();
        p2.display();

        showTotalProducts();
    }
}