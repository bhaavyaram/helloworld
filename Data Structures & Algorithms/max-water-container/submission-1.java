class Solution {
    public int maxArea(int[] heights) {
        int area=0;
        int maxarea=0;
        int left = 0;
        int right = heights.length-1;
        while(left<right)
        {
            area=(right-left)*Math.min(heights[left],heights[right]);
            maxarea = Math.max(area,maxarea);
            if(heights[left]>=heights[right])
            {
                right--;
            }else{
                left++;
            }

        }
        return maxarea;

    }
}
