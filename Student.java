package studentbootcamp;
import java.util.Scanner;
public class Student {
    String name;
    int rollNo;

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollNo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter details of Student 1");
        System.out.println("Enter Name: ");
        s1.name = sc.nextLine();
        System.out.println("Enter Roll No: ");
        s1.rollNo = sc.nextInt();
        sc.nextLine();

        System.out.println("\nEnter details of Student 2");
        System.out.println("Enter Name: ");
        s2.name = sc.nextLine();
        System.out.println("Enter Roll No: ");
        s2.rollNo = sc.nextInt();

        System.out.println("\nStudent 1 Details:");
        s1.display();

        System.out.println("\nStudent 2 Details:");
        s2.display();

        sc.close();
    }
}