class Solution {
    public int maxArea(int[] heights) {
        int st = 0;
        int end = heights.length - 1;

        int max = 0;

        while(st < end){
            max = Math.max(max, Math.min(heights[st], heights[end]) * (end - st));

            if(heights[st] < heights[end]) st++;
            else end--;
        }

        return max;
    }
}
