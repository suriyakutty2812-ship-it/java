
class TypePromotion {

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        int result = a + b;

        System.out.println("Byte Addition: " + result);

        char ch = 'A';
        int value = ch + 5;

        System.out.println("Character Addition: " + value);

        int x = 100;
        double y = 20.5;

        double total = x + y;

        System.out.println("Mixed Addition: " + total);

        short s = 10;
        int multiplied = s * 5;

        System.out.println("Multiplication: " + multiplied);

        long l = 100000L;
        float f = 20.5f;

        float answer = l + f;

        System.out.println("Long and Float: " + answer);
    }
}
