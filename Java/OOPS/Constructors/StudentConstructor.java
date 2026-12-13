class StudentConstructor {
    String name;
    int roll;
    String dept;
    // No-argument constructor
    StudentConstructor() {
        this.name = "Not Assigned";
        this.roll = 0;
        this.dept = "Not Assigned";
    }
    // Parameterized constructor
    StudentConstructor(String name, int roll, String dept) {
        this.name = name;
        this.roll = roll;
        this.dept = dept;
    }
    // Constructor overloading
    StudentConstructor(String name, int roll) {
        this.name = name;
        this.roll = roll;
        this.dept = "Not Assigned";
    }
    void display() {
        System.out.println("\nName: " + name);
        System.out.println("Roll Number: " + roll);
        System.out.println("Department: " + dept);
    }
}

class Main {
    public static void main(String[] args) {

        StudentConstructor dc1 = new StudentConstructor();
        StudentConstructor dc2 = new StudentConstructor("Lalitha", 1, "AIML");
        StudentConstructor dc3 = new StudentConstructor("Lalitha", 2);

        dc1.display();
        dc2.display();
        dc3.display();
    }
}
