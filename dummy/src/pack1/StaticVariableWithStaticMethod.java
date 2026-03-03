package pack1;

class Student {
    static int count = 0; // static variable shared by all objects
    String name;

    Student(String name) {
        this.name = name;
        count++; // increment static count whenever a new object is created
    }

    void display() {
        System.out.println("Name: " + name);
    }

    static void totalStudents() {
        System.out.println("Total students created: " + count);
    }
}

public class StaticVariableWithStaticMethod {
    public static void main(String[] args) {
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");
        Student s3 = new Student("Charlie");

        s1.display();
        s2.display();
        s3.display();

        Student.totalStudents(); // Access static method using class name
    }
}
