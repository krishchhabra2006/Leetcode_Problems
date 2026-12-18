class Solution {
    public int digit_sum(int n){
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum+=digit;
            n/=10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        Map<Integer,Long> mp=new HashMap<>();
        int p=0;
        long count=0;
        for(int j=0;j<n;j++){
            while(j>=p+d && p<j){
                int p_sum=digit_sum(nums[p]);
                mp.put((p_sum),mp.getOrDefault(p_sum,0L)+1);
                p++;

            }
            int sum=digit_sum(nums[j]);
            count+=mp.getOrDefault(sum,0L);
        }
        return count;

        
        
    }
}