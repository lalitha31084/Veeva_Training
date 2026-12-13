class Student {
    // 1. Different number of parameters
    void display(String name) {
        System.out.println("\nName: " + name);
    }
    void display(String name, int age) {
        System.out.println("\nName: " + name);
        System.out.println("Age: " + age);
    }
    // 2. Different data types of parameters
    void display(int marks) {
        System.out.println("\nMarks: " + marks);
    }
    void display(double marks) {
        System.out.println("\nDecimal Marks: " + marks);
    }
    // 3. Different order of parameters
    void display(int age, String name) {
        System.out.println("\nAge: " + age);
        System.out.println("Name: " + name);
    }
    // 4. Different combination of parameter types
    void display(String name, double percentage) {
        System.out.println("\nName: " + name);
        System.out.println("Percentage: " + percentage);
    }
}
public class MethodOverloading {
    public static void main(String[] args) {

        Student stu = new Student();
        stu.display("Lalitha");
        stu.display("Lalitha", 21);
        stu.display(95);
        stu.display(95.5);
        stu.display(21, "Lalitha");
        stu.display("Lalitha", 97.5);
    }
}

