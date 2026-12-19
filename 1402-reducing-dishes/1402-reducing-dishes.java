class Solution {
    public int maxSatisfaction(int[] sat) {
        Arrays.sort(sat);
        int n=sat.length;
        int res=0;
        int prevsum=0;
        for(int i=n-1;i>=0;i--){
            prevsum+=sat[i];
            if(prevsum<0) break;
            res+=prevsum;
        } 
        return res;       
        
    }
}