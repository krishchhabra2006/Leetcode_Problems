class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        List<String> path=new ArrayList<>();
        helper(0,s,path,ans);
        return ans;
        
    }
    public void helper(int idx,String s,List<String> path,List<List<String>> ans){
        if(idx==s.length()){
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int i=idx;i<s.length();i++){
            if(isPallindrome(s,idx,i)){
                path.add(s.substring(idx,i+1));
                helper(i+1,s,path,ans);
                path.remove(path.size()-1);
            }
        }
    }
    public boolean isPallindrome(String s,int st,int end){
        while(st<=end){
            if(s.charAt(st++)!=s.charAt(end--)) return false;
        }
        return true;
    }
}