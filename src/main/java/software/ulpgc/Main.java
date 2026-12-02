package software.ulpgc;

public class Main {
    public static void main(String[] args) {
        Worker worker = new Worker(40, 12.50, "Marco");
        System.out.println(worker.getFullName());
        System.out.println(worker.getSalary());
    }
}
