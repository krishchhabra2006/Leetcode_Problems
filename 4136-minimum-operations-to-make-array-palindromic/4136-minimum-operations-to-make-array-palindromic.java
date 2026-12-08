import java.util.HashMap;
import java.util.Map;
class Solution {
    private Map<Integer, Integer> parent=new HashMap<>();
    private int find(int x){
        if(!parent.containsKey(x)){
            parent.put(x,x);
            return x;
        }
        if(parent.get(x)==x)  return x;
        int root=find(parent.get(x));
        parent.put(x, root);
        return root;
    }
    public int minOperations(int[] nums){
        parent.clear();
        int n=nums.length;
        int count=0;
        for(int left=0,right=n-1;left<right;++left,--right){
            int rL=find(nums[left]);
            int rR=find(nums[right]);
            if(rL!=rR){
                parent.put(rL,rR);
                count++;
            }
        }
        return count;
    }
}