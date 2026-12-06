class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        hm={}
        result=[]
        for num in nums:
            if num in hm:
                hm[num] +=1
            else:
                hm[num]=1
        sorted_hm = sorted(hm.keys(),key=lambda x:hm[x],reverse=True)
        print(sorted_hm)
        return sorted_hm[:k]
        

        
        