class College {
    String name;
    int age;

    College(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
class Engineering extends College {
    String dept;
    String pLang;

    Engineering(String name, int age, String dept, String pLang) {
        super(name, age);

        this.dept = dept;
        this.pLang = pLang;
    }
    void displayEngineering() {
        System.out.println("Engineering Student Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + dept);
        System.out.println("Programming Language: " + pLang);
        System.out.println();
    }
}
class Medical extends College {
    String hname;
    String spec;

    Medical(String name, int age, String hname, String spec) {
        super(name, age);
        this.hname = hname;
        this.spec = spec;
    }
    void displayMedical() {
        System.out.println("Medical Student Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Hospital Name: " + hname);
        System.out.println("Specialization: " + spec);
    }
}
public class HierarchicalInheritance{
    public static void main(String[] args) {

        Engineering e = new Engineering("Lalitha", 22, "AIML", "Java");
        Medical m = new Medical("Ravi", 21, "City Hospital", "Cardiology");
        e.displayEngineering();
        m.displayMedical();
    }
}


