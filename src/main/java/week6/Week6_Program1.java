package week6;

class Person {
    String name;
    int age;

    Person(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String course;

    Student(String n, int a, String c) {
        super(n, a);
        course = c;
    }

    void display() {
        super.display();
        System.out.println("Course: " + course);
    }
}

public class Week6_Program1 {
    public static void main(String[] args) {
        Student s1 = new Student("Alex", 20, "Computer Science");
        s1.display();
    }
}
