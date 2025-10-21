import java.util.*;

public class FindKDistantIndices {
    public static List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> keyIndices = new ArrayList<>();
        List<Integer> result = new ArrayList<>();

        // Step 1: Find all indices where nums[j] == key
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key) {
                keyIndices.add(i);
            }
        }

        // Step 2: For each index, check if it's within distance k of any key index
        for (int i = 0; i < nums.length; i++) {
            for (int j : keyIndices) {
                if (Math.abs(i - j) <= k) {
                    result.add(i);
                    break; // move to next i once condition met
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {3, 4, 9, 1, 3, 9, 5};
        int key = 9;
        int k = 1;

        List<Integer> result = findKDistantIndices(nums, key, k);
        System.out.println(result); // Output: [1, 2, 3, 5, 6]
    }
}
