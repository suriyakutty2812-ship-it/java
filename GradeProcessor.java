
class GradeProcessor {

    static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    static char calculateGrade(int mark) {

        if (mark >= 90)
            return 'A';
        else if (mark >= 80)
            return 'B';
        else if (mark >= 70)
            return 'C';
        else if (mark >= 60)
            return 'D';
        else
            return 'F';
    }

    public static void main(String[] args) {

        double c = 37;

        System.out.println("Celsius: " + c);
        System.out.println("Fahrenheit: "
                + celsiusToFahrenheit(c));

        double f = 98.6;

        System.out.println("Converted Celsius: "
                + fahrenheitToCelsius(f));

        int mark = 85;

        System.out.println("Mark: " + mark);
        System.out.println("Grade: "
                + calculateGrade(mark));
    }
}
