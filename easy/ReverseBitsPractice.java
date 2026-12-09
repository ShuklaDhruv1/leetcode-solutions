public class ReverseBitsPractice {

    public static int reverseBits(int n) {

        int result = 0;

        for (int i = 0; i < 32; i++) {

            // Shift result left
            result = result << 1;

            // Add last bit of n
            result = result | (n & 1);

            // Remove last bit from n
            n = n >>> 1;
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 43261596;

        System.out.println(reverseBits(n));
    }
}
