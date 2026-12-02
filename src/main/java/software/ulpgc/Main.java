package software.ulpgc;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Mario", 6.2, 5.1);
        System.out.println(student1.getName());
        System.out.println(student1.approved());
    }
}
