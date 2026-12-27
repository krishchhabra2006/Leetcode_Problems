class Solution {
    public static List<Integer> solve(String s){
        int n=s.length();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='+'|| ch=='-'||ch=='*'){
                List<Integer> l=solve(s.substring(0,i));
                List<Integer> r=solve(s.substring(i+1));
                for(int x:l){
                    for(int y:r){
                        if(ch=='+') ans.add(x+y);
                        else if(ch=='-') ans.add(x-y);
                        else ans.add(x*y);
                    }
                }
            }
        }
        if(ans.size()==0) ans.add(Integer.parseInt(s));
        return ans;
    }
    public List<Integer> diffWaysToCompute(String exp) {
        return solve(exp);
    }
}