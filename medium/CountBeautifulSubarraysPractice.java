import java.util.HashMap;

public class CountBeautifulSubarraysPractice {

    public static long beautifulSubarrays(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Empty prefix ka XOR = 0
        map.put(0, 1);

        int prefixXor = 0;
        long count = 0;

        for (int num : nums) {

            // Running XOR
            prefixXor ^= num;

            // Same prefix XOR mila toh XOR = 0
            count += map.getOrDefault(prefixXor, 0);

            // Current prefix XOR store karo
            map.put(
                prefixXor,
                map.getOrDefault(prefixXor, 0) + 1
            );
        }

        return count;
    }

    public static void main(String[] args) {

        int[] nums = {4, 3, 1, 2, 4};

        System.out.println(beautifulSubarrays(nums));
    }
}
