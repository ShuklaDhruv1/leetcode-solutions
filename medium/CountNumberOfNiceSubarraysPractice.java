import java.util.HashMap;

public class CountNumberOfNiceSubarraysPractice {

    public static int numberOfSubarrays(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefixOdd = 0;
        int count = 0;

        for (int num : nums) {

            // Count odd numbers
            if (num % 2 != 0) {
                prefixOdd++;
            }

            // Required prefix
            int required = prefixOdd - k;

            // Count valid subarrays
            count += map.getOrDefault(required, 0);

            // Store current prefix
            map.put(
                prefixOdd,
                map.getOrDefault(prefixOdd, 0) + 1
            );
        }

        return count;
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 2, 1, 1};
        int k = 3;

        System.out.println(numberOfSubarrays(nums, k));
    }
}
