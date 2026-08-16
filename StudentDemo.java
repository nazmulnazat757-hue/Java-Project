class Student {
    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println();
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Student s1 = new Student("Rahim", 101);
        Student s2 = new Student("Karim", 102);
        Student s3 = new Student("Nila", 103);

        s1.display();
        s2.display();
        s3.display();
    }
}