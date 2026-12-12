class Solution {
    public long maxProduct(int[] nums) {
        
        long ans = 100000L;
        int n = nums.length;

        for(int i=0; i<n; i++){
            nums[i] = Math.abs(nums[i]);
        }

        Arrays.sort(nums);

        return ans*Math.abs(nums[n-1])*Math.abs(nums[n-2]);

    }
}