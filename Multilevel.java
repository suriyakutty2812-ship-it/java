
class Person {

    void showPerson() {
        System.out.println("I am a Person");
    }
}

class Student extends Person {

    void showStudent() {
        System.out.println("I am a Student");
    }
}

class Graduate extends Student {

    void showGraduate() {
        System.out.println("I am a Graduate");
    }
}

class Multilevel {

    public static void main(String[] args) {

        Graduate g = new Graduate();

        g.showPerson();
        g.showStudent();
        g.showGraduate();
    }
}
