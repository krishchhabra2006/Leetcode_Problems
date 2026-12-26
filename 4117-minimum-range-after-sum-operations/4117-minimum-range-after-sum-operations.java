class Solution {
    public int minRange(int a, int b, int c) {
        int max=Math.max(a,Math.max(b,c));
        int min=Math.min(a,Math.min(b,c));
        if(max>b+c) a=b+c;
        else if(max>a+c) b=a+c;
        else if(max>a+b) c=b+a;
        int max1=Math.max(a,Math.max(b,c));
        int min1=Math.min(a,Math.min(b,c));
        return max1-min1;

        
        
    }
}