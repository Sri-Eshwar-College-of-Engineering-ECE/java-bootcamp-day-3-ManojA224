public class Car {

    String brand;
    int price;

    static String company = "ABC Motors";

    public void display() {
        System.out.println("Company : " + company);
        System.out.println("Brand   : " + brand);
        System.out.println("Price   : " + price);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {

        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.price = 800000;

        Car car2 = new Car();
        car2.brand = "Hyundai";
        car2.price = 600000;

        Car car3 = new Car();
        car3.brand = "BMW";
        car3.price = 4500000;

        car1.display();
        car2.display();
        car3.display();
    }
}