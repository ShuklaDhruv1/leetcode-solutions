public class SumOfTwoIntegersPractice {

    public static int getSum(int a, int b) {

        while (b != 0) {

            // Calculate sum without carry
            int sum = a ^ b;

            // Calculate carry
            int carry = (a & b) << 1;

            // Update values
            a = sum;
            b = carry;
        }

        return a;
    }

    public static void main(String[] args) {

        int a = 2;
        int b = 3;

        System.out.println(getSum(a, b));
    }
}
