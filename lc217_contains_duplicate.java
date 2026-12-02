package leetcode;
import java.util.*;

public class lc217_contains_duplicate {
	
	public static boolean containsDuplicate(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> scores = new HashMap<>();
        for (int i = 0; i < n; i++) {
        	int currentCount = scores.getOrDefault(nums[i], 0);
        	if (currentCount > 1) {
        		return true;
        	}
        	scores.put(nums[i], currentCount + 1);
        }
        return false;
    }

	public static void main(String[] args) {
		int[] test = {1,2,3,1};
		containsDuplicate(test);
	}

}
