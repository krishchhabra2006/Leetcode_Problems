class Solution {
    private final String[] map;
    public Solution(){
        map=new String[]{"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};  
    }
    public  void solve(String s,int idx,String digits,List<String> ans){
        if(idx==digits.length()){
            ans.add(s);
            return;
        }
        String current= map[digits.charAt(idx)-'0'];
        for(int i=0;i<current.length();i++){
            solve(s+current.charAt(i),idx+1,digits,ans);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        String s="";
        solve(s,0,digits,ans);
        return ans;
    }
}