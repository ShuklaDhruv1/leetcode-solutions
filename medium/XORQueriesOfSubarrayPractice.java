import java.util.Arrays;

public class XORQueriesOfSubarrayPractice {

    public static int[] xorQueries(int[] arr, int[][] queries) {

        int n = arr.length;

        // Prefix XOR array
        int[] prefix = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] ^ arr[i];
        }

        int[] result = new int[queries.length];

        // Process each query
        for (int i = 0; i < queries.length; i++) {

            int left = queries[i][0];
            int right = queries[i][1];

            if (left == 0) {
                result[i] = prefix[right];
            } else {
                result[i] = prefix[right] ^ prefix[left - 1];
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 4, 8};

        int[][] queries = {
            {0, 1},
            {1, 2},
            {0, 3},
            {3, 3}
        };

        System.out.println(
            Arrays.toString(xorQueries(arr, queries))
        );
    }
}
