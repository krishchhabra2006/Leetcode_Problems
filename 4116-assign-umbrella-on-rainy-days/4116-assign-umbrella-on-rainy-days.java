class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] answer=new String[n];
        int alicecount=0;
        int bobcount=0;
        for(int i=0;i<n;++i) {
            boolean alice=(i<n-1 && rain[i]==1 && rain[i+1]==1);
            boolean bob=(rain[i]==1);
            if(alice && bob){
                if(alicecount<=bobcount){
                    answer[i]="Alice";
                    alicecount++;
                } 
                else{
                    answer[i]="Bob";
                    bobcount++;
                }
            } 
            else if(bob){
                answer[i]="Bob";
                bobcount++;
            }
            else{
                answer[i]="None";
            }
        }
        return answer;
    }
}