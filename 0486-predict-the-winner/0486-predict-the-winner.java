class Solution {
    public boolean helper(int[] nums,int l,int r,int s1,int s2,int p){
        if(l>r){
            return s1>=s2;
        }
        if(p==1){
            return (helper(nums,l+1,r,s1+nums[l],s2,0)) || (helper(nums,l,r-1,s1+nums[r],s2,0));
        }
        else return (helper(nums,l+1,r,s1,s2+nums[l],1) && helper(nums,l,r-1,s1,s2+nums[r],1));
    }

    public boolean predictTheWinner(int[] nums) {
        int n=nums.length;
        int s1=0,s2=0;
        return helper(nums,0,n-1,s1,s2,1);
        
        
        
    }
}