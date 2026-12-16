class Solution {
    public int maxArea(int[] height) {
        int l=0;
        int r=height.length-1;
        int max_area=0;
        while(l<=r){
            int curr_width=r-l;
            int curr_height=Math.min(height[l],height[r]);
            max_area=Math.max(max_area,curr_width*curr_height);
            if(height[l]<=height[r]){
                l++;
            }
            else r--;
        }        
        return max_area;
    }
}
