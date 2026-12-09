import java.util.ArrayList;
import java.util.List;

class Find All Numbers Disappeared in an Array {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> list = new ArrayList<>();

        boolean[] found = new boolean[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            found[nums[i]] = true;
        }

        for (int i = 1; i <= nums.length; i++) {
            if (!found[i]) {
                list.add(i);
            }
        }

        return list;
    }
}