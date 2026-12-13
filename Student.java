
class Student {

    int rollNo;
    String name;
    int marks;

    Student() {
        rollNo = 0;
        name = "Unknown";
        marks = 0;
    }

    Student(int r, String n, int m) {
        rollNo = r;
        name = n;
        marks = m;
    }

    Student(Student s) {
        rollNo = s.rollNo;
        name = s.name;
        marks = s.marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student(101, "Arun", 90);

        Student s3 = new Student(s2);

        s1.display();
        s2.display();
        s3.display();
    }
}
