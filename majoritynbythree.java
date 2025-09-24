import java.util.*;
public class majoritynbythree {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read input line
        String line = sc.nextLine();
        String[] tokens = line.split(" ");
        int[] nums = new int[tokens.length];

        // Convert input to integer array
        for (int i = 0; i < tokens.length; i++) {
            nums[i] = Integer.parseInt(tokens[i]);
        }

        // Find the majority element (more than n/3 times)
        int n = nums.length;
        int threshold = n / 3;
        Map<Integer, Integer> countMap = new HashMap<>();

        // Count occurrences of each number
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // Find and print the majority element
        for (int key : countMap.keySet()) {
            if (countMap.get(key) > threshold) {
                System.out.println(key);
                break;  // We assume that the majority element always exists
            }
        }

        sc.close();
    }
}


