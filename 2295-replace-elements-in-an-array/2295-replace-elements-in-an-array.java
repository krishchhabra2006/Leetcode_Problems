class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        int n=nums.length;
        int m=op.length;
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(nums[i],i);

        }
        for(int []x:op){
            int pos=mp.remove(x[0]);
            nums[pos]=x[1];
            mp.put(x[1],pos);
        }
        return nums;
    }
}