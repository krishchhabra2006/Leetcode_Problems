class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        StringBuilder sb=new StringBuilder();
        boolean ok=false;
        for(int i=0;i<n;i++){
            sb.append(words[i]);
            if(sb.toString().equals(s)){
                ok=true;
                break;
            }
            
        }
        if(ok) return true;
        return false;   
    }
}