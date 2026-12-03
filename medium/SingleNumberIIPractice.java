public class SingleNumberIIPractice {

    public static int singleNumber(int[] nums) {

        int result = 0;

        // Check all 32 bits
        for (int i = 0; i < 32; i++) {

            int count = 0;

            // Count set bits
            for (int num : nums) {

                if (((num >>> i) & 1) == 1) {
                    count++;
                }
            }

            // Keep remainder after dividing by 3
            if (count % 3 != 0) {
                result |= (1 << i);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {2, 2, 3, 2};

        System.out.println(singleNumber(nums));
    }
}
