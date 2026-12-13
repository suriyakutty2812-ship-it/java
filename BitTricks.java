
class BitTricks {

    static void swap(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap: " + a + " " + b);
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            count += n & 1;
            n = n >>> 1;
        }

        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        System.out.println("Power of 2: "
                + isPowerOfTwo(8));

        System.out.println("Set Bits: "
                + countSetBits(7));

        System.out.println("Odd: " + isOdd(5));

        System.out.println("Multiply by 8: "
                + multiplyBy8(5));

        System.out.println("Divide by 4: "
                + divideBy4(20));

        int n = -8;

        System.out.println("Right Shift: " + (n >> 2));
        System.out.println("Unsigned Shift: " + (n >>> 2));
    }
}
