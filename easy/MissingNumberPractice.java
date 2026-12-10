public class MissingNumberPractice {

    public static int missingNumber(int[] nums) {

        int xor = nums.length;

        for (int i = 0; i < nums.length; i++) {

            xor ^= i;
            xor ^= nums[i];

        }

        return xor;
    }

    public static void main(String[] args) {

        int[] nums = {3, 0, 1};

        System.out.println(missingNumber(nums));
    }
}
