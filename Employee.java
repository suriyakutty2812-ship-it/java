
class Employee {

    int id;
    String name;
    double salary;

    Employee() {
        this(101, "Unknown", 10000);
    }

    Employee(int id, String name) {
        this(id, name, 20000);
    }

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee(102, "Arun");
        Employee e3 = new Employee(103, "Kumar", 30000);

        e1.display();
        e2.display();
        e3.display();
    }
}
