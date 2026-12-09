
import java.util.HashMap;

class Count Number of Bad Pairs.java
 {
    public long countBadPairs(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        long badPairs = 0;
        
        for (int i = 0; i < nums.length; i++) {
            int key = nums[i] - i;

            int goodPairs = map.getOrDefault(key, 0);

            badPairs += i - goodPairs;

            map.put(key, goodPairs + 1);
        }

        return badPairs;
    }
}