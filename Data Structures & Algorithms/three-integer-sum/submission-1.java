class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        Set<List<Integer>> set = new HashSet<>();
        for(int i=0; i<n-2; i++){
            int st = i+1;
            int end = n-1;

            while(st < end){
                if(nums[i] + nums[st] + nums[end] == 0){
                    List<Integer> ans = Arrays.asList(nums[i], nums[st], nums[end]);
                    set.add(ans);
                    st++;
                    end--;
                } else if(nums[i] + nums[st] + nums[end] > 0){
                    end--;
                } else st++;
            }
        }

        return new ArrayList<>(set);
    }
}