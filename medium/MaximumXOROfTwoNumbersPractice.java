public class MaximumXOROfTwoNumbersPractice {

    static class TrieNode {
        TrieNode[] child = new TrieNode[2];
    }

    static class Trie {
        TrieNode root = new TrieNode();

        // Insert number into Trie
        public void insert(int num) {

            TrieNode node = root;

            for (int i = 31; i >= 0; i--) {

                int bit = (num >>> i) & 1;

                if (node.child[bit] == null) {
                    node.child[bit] = new TrieNode();
                }

                node = node.child[bit];
            }
        }

        // Find maximum XOR with given number
        public int findMaxXOR(int num) {

            TrieNode node = root;
            int result = 0;

            for (int i = 31; i >= 0; i--) {

                int bit = (num >>> i) & 1;
                int opposite = 1 - bit;

                if (node.child[opposite] != null) {

                    result |= (1 << i);
                    node = node.child[opposite];

                } else {

                    node = node.child[bit];
                }
            }

            return result;
        }
    }

    public static int findMaximumXOR(int[] nums) {

        Trie trie = new Trie();

        // Insert all numbers
        for (int num : nums) {
            trie.insert(num);
        }

        int max = 0;

        // Find maximum XOR
        for (int num : nums) {
            max = Math.max(max, trie.findMaxXOR(num));
        }

        return max;
    }

    public static void main(String[] args) {

        int[] nums = {3, 10, 5, 25, 2, 8};

        System.out.println(findMaximumXOR(nums));
    }
}
