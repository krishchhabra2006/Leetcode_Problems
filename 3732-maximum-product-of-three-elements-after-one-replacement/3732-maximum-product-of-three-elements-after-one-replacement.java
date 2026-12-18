class Solution {
    public long maxProduct(int[] nums) {
        long first=0;
        long second=0;
        int n=nums.length;
        for(long x:nums){
            long v=(long)Math.abs(x);
            if(v>=first){
                second=first;
                first=v;

            }
            else if(v>second){
                second=v;
            }
            
        }
        return first*second*100000L;

        
    }
}