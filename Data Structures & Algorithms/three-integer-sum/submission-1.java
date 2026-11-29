class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int idx = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int tgt = nums[i];
            int newtgt = -nums[i];
            idx = i;
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int j = i + 1; j < nums.length; j++) {
                if (j != i) {
                    if (map.containsKey(newtgt - nums[j])) {
                        result.add(new ArrayList<>(Arrays.asList(tgt, nums[j], newtgt - nums[j])));
                        while (j + 1 < nums.length && nums[j] == nums[j + 1]) {
                            j++;
                        }
                    }
                    map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
                }
            }
        }
        return result;
    }
}
