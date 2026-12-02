package software.ulpgc;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(25, 20.0, "Jamón");
        System.out.println(product1.getName());
        System.out.println(product1.getPrice());
    }
}
