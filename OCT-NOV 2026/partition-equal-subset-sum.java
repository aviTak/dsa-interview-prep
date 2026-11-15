import java.util.*;

class Solution {
    public static void main(String args[]) {
        int[] nums = {1,2,3,4};
        System.out.println(equalPartition(nums));
    }
    
    public static boolean equalPartition(int[] nums) {
        if (nums == null) {
            return false;
        }

        int N = nums.length;

        if (N == 0) {
            return false;
        }

        int target = 0;
        for (int i = 0; i < N; i++) {
            target += nums[i];
        }

        if (target % 2 != 0) {
            return false;
        }
        target/=2;

        boolean dp[] = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            for (int i = target; i >= num; i--) {
                dp[i] = dp[i] || dp[i - num];
            }
        }

        return dp[target];
    }
}
