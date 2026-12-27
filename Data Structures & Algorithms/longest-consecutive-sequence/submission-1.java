class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length < 2) return nums.length;
        Arrays.sort(nums);
        int max = 1;

        int i=1;

        while(i<nums.length){
            int temp = 1;
            while(i < nums.length && (nums[i-1] + 1 == nums[i] || nums[i-1] == nums[i])){
                if(nums[i] != nums[i-1]) temp++;
                i++;
            }
            i++;
            max = Math.max(max, temp);
        }

        return max;
    }
}
