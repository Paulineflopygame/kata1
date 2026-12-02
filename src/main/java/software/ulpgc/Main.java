package software.ulpgc;

public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Jason", 12.50, 20 * 8);
        System.out.println(employee1.getName());
        System.out.println(employee1.getSalary());
    }
}
