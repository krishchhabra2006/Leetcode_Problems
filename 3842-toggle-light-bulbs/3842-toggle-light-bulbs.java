class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        List<Integer> l=new ArrayList<>();
        int count=0;
        for(int i=0;i<n;i++){
            if(Collections.frequency(bulbs,bulbs.get(i))%2!=0){
                if(!l.contains(bulbs.get(i))) l.add(bulbs.get(i));
            }
            else continue;
        }
        l.sort(Comparator.naturalOrder());
        return l;
        
        
    }
}