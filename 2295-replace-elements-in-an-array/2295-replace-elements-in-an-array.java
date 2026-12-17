class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        Map<Integer,Integer> map = new HashMap<>();

        int n = nums.length;    
        for(int i=0; i<n; i++){
            map.put(nums[i],i);
        }
        
        int m  = operations.length;
        for(int i=0; i<m; i++){
            int a = operations[i][0];
            int b = operations[i][1];

            int index = map.get(a);
            nums[index] = b;
            map.put(nums[index],index);
        }

        return nums;
    }
}