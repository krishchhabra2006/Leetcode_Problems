public class Solution {
    public int trap(int[] height){

        int l=0;
        int r=height.length-1;
        int total=0;
        int leftmax=0;
        int rightmax=0;
        while(l<=r){
            if(height[l]<height[r]){
                if(height[l]>=leftmax){
                    leftmax=height[l];
                }
                else total+=leftmax-height[l];
                l++;
            }
            else {
                if(height[r]>=rightmax){
                    rightmax=height[r];
                }
                else total+=rightmax-height[r];
                r--;

            }
        }
        return total;
    }
}