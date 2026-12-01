import java.util.HashMap;

public class SubarrayXOREqualsKPractice {

    public static int subarrayXor(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Empty prefix XOR = 0
        map.put(0, 1);

        int prefixXor = 0;
        int count = 0;

        for (int num : nums) {

            // Calculate running XOR
            prefixXor ^= num;

            // Find required previous XOR
            int required = prefixXor ^ k;

            // Count matching prefixes
            count += map.getOrDefault(required, 0);

            // Store current prefix XOR
            map.put(
                prefixXor,
                map.getOrDefault(prefixXor, 0) + 1
            );
        }

        return count;
    }

    public static void main(String[] args) {

        int[] nums = {4, 2, 2, 6, 4};
        int k = 6;

        System.out.println(subarrayXor(nums, k));
    }
}
