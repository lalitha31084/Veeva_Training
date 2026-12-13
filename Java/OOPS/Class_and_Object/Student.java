class Student{
    String name;
    int rollNumber;
    String branch;
    void display(){
        System.out.println("Name: "+name);
        System.out.println("RollNUmber: "+rollNumber);
        System.out.println("Branch: "+branch);
    }
}

class Main {
    public static void main(String[] args) {
        Student stu=new Student();
        stu.name="Lalitha";
        stu.rollNumber=1;
        stu.branch="AIML";
        stu.display();
    }
        
}
    
