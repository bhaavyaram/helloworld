class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        result=[0]*2
        m={}
        for i in range(len(nums)):
            if target-nums[i] in m:
                result[0]=m[target-nums[i]]
                result[1]=i
                return result
            m[nums[i]]=i
        
