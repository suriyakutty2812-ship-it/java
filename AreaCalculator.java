
class AreaCalculator {

    int area(int side) {
        return side * side;
    }

    int area(int length, int breadth) {
        return length * breadth;
    }

    double area(double radius) {
        return 3.14 * radius * radius;
    }

    double area(double base, double height, boolean triangle) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        AreaCalculator obj = new AreaCalculator();

        System.out.println("Square Area: " + obj.area(5));

        System.out.println("Rectangle Area: "
                + obj.area(10, 5));

        System.out.println("Circle Area: "
                + obj.area(7.0));

        System.out.println("Triangle Area: "
                + obj.area(10.0, 5.0, true));
    }
}
