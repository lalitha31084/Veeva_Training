class Person {
    String name;
    int age;

    void displayP() {
        System.out.println("This is parent class");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {

    String dept;
    int marks;
    Student(String name, int age, String dept, int marks) {
        this.name = name;
        this.age = age;
        this.dept = dept;
        this.marks = marks;
    }
    void displayS() {
        System.out.println("This is Student class");
        System.out.println("Department: " + dept);
        System.out.println("Marks: " + marks);
    }
}
class SingleInheritance {
    public static void main(String[] args) {

        Student s = new Student("Lalitha", 22, "AIML", 100);

        s.displayP();
        s.displayS();
    }
}



