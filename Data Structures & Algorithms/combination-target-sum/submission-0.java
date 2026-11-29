class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        bt(nums,target,result,new ArrayList<>(),0);
        return result;
    }
    public void bt(int[] nums, int target, List<List<Integer>>res,List<Integer>current,int idx)
    {
        if(target==0)
        {
            res.add(new ArrayList<>(current));
            return;
        }
        if(idx>=nums.length || target<0)
        {
            return;
        }

        //take
        current.add(nums[idx]);
        bt(nums,target-nums[idx],res,current,idx);

        //not-take
        current.remove(current.size()-1);
        bt(nums,target,res,current,idx+1);
    }
}
