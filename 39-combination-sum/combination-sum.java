class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        back(nums, 0, target, new ArrayList<>(), ans);
        return ans;
    }

    public void back(int[] nums, int start, int rem, List<Integer> current, List<List<Integer>> result) {
        if(rem==0){
            result.add(new ArrayList<>(current));
            return;
        }

        for(int i=start;i<nums.length;i++){
            int num = nums[i];

            if(num>rem){
                continue;
            }

            current.add(num);
            back(nums,i,rem-num,current,result);
            current.remove(current.size()-1);
        }
    }
}
