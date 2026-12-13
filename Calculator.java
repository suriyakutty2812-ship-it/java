
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        Calculator obj = new Calculator();

        System.out.println("Integer Addition: "
                + obj.add(10, 20));

        System.out.println("Double Addition: "
                + obj.add(10.5, 20.5));

        System.out.println("Three Number Addition: "
                + obj.add(10, 20, 30));
    }
}
