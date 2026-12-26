class Solution {
    public String decryptMessage(String s) {
        StringBuilder ans=new StringBuilder();
        String [] word=s.split(" ");
        for(String x:word){
            int idx=x.indexOf('#');
            String str=x.substring(0,idx);
            int key=Integer.parseInt(x.substring(idx+1))%26;
            for(char ch:str.toCharArray()){
               char res=(char)('a'+(ch-'a'-key+26)%26);
                ans.append(res);
            }
            ans.append(" ");
        }
        return ans.substring(0,ans.length()-1);
       

        
    }
}