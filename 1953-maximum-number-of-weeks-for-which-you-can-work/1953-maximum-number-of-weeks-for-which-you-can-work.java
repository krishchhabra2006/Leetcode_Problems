class Solution {
    public long numberOfWeeks(int[] miles) {
        int n=miles.length;
        long maxi=0;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=miles[i];
            maxi=Math.max(maxi,(long)miles[i]);

        }
        long rest_sum=sum-maxi;
        if(maxi>rest_sum){
            return 2*rest_sum+1;

        }
        return sum;
    }
}