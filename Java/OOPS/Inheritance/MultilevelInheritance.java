class Person {

    String name;
    int age;

    void displayP() {
        System.out.println("\nThis is Person class");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {

    String dept;
    int roll;
    int marks;

    Student(String name, int age, String dept, int marks) {
        this.name = name;
        this.age = age;
        this.dept = dept;
        this.marks = marks;
    }
    void displayS() {
        System.out.println("\nThis is Student class");
        System.out.println("Department: " + dept);
        System.out.println("Marks: " + marks);
    }
}
class Hostler extends Student {

    String hname;
    int hroom;

    Hostler(String name, int age, String dept, int marks,
            String hname, int hroom) {

        super(name, age, dept, marks);

        this.hname = hname;
        this.hroom = hroom;
    }
    void displayH() {
        System.out.println("\nThis is Hostler class");
        System.out.println("Hostel Name: " + hname);
        System.out.println("Hostel Room Number: " + hroom);
    }
}
public class MultilevelInheritance {
    public static void main(String[] args) {
      
        Hostler h = new Hostler("Lalitha", 22, "AIML", 100,"Aditya Hostel", 205);
        h.displayP();
        h.displayS();
        h.displayH();
    }
}
