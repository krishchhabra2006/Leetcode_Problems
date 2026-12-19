class Solution {
    public int maximumEnergy(int[] energy, int k) {
        int n=energy.length;
        int [] res=new int[n];
        int ans=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            res[i]=energy[i]+(i+k<n ? res[i+k]:0);
            ans=Math.max(ans,res[i]);
        }
        return ans;



         
        
    }
}