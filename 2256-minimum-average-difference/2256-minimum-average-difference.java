class Solution {
    public int minimumAverageDifference(int[] a) {
        int n=a.length;
        long min=Long.MAX_VALUE;
        long sum=0;
        int ans=0;
        long pre=0;
        for(int i=0;i<n;i++) sum+=a[i];
        for(int i=0;i<n;i++){
            pre+=a[i];
            long l=pre/(i+1);
            long r=(i==n-1) ? 0:(sum-pre)/(n-i-1);
            long res=Math.abs(l-r);
            if(res<min){
                min=res;
                ans=i;
            }
        }
        return ans;
    }
}