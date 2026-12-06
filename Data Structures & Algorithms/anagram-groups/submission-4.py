class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        hm={}
        result=[]
        for stng in strs:
            sorted_str=("".join(sorted(stng)))
            if sorted_str not in hm:
                hm[sorted_str]=[]
            hm[sorted_str].append(stng)
        for element in hm:
            result.append(hm[element])
        return result

            