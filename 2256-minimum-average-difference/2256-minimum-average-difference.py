class Solution:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        total = sum(nums)
        n = len(nums)
        sum2=0
        min = 1000000000
        ans = -1
        diff = 0

        for i in range(0,n):
            sum2+= nums[i]
            if n-i-1 is not 0 :
                diff = abs((sum2//(i+1))- ((total-sum2)//(n-i-1)))
            else:
                diff = abs((sum2//(i+1)))
            if diff < min:
                ans = i
                min = diff
        
        return ans


        
        