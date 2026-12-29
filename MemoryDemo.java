class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class MemoryDemo {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Uday");
        Student s2 = new Student(102, "Rahul");
        Student s3 = new Student(103, "Kiran");

        s1.display();
        s2.display();
        s3.display();
    }
}