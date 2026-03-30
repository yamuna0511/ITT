// DFS put item one by one, time O(k!*k^(N-k)), space O(N)
class Solution {
    
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int[] buckets = new int[k];
        int sum = Arrays.stream(nums).sum();
        Arrays.sort(nums); // Optimization 1: put larger items into buckets first
				int target = sum / k;
        return sum % k == 0 && target >= nums[0] && dfs(nums, nums.length - 1, buckets, target);
    }
    
    // Return whether it's possible to put nums[0...i] into buckets to make the sum of each bucket equal to target
    private boolean dfs(int[] nums, int i, int[] buckets, int target) {
        if (i < 0) {
            return true;
        }
        int num = nums[i];
        for (int j = 0; j < buckets.length; j++) {
            if (num + buckets[j] <= target) {
                buckets[j] += num;
                if (dfs(nums, i - 1, buckets, target)) {
                    return true;
                }
                // backtrack
                buckets[j] -= num;
            }
            if (buckets[j] == 0) { // Optimization 2: only try first empty bucket
                break;
            }
        }
        return false;
    }
}