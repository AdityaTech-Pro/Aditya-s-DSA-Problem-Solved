class Solution {
    public String kthDistinct(String[] arr, int k) {
        String ans="";
        int n=arr.length;
        int count=0;
        HashMap<String, Integer> map=new HashMap<>();
        for(String s:arr){
            map.put(s, map.getOrDefault(s,0)+1);
        }
        
        for(String ss : arr){
            if(map.get(ss)==1){
                count++;
            }
            if(count==k){
                ans+=ss;
                break;
            }
        }
        return ans;
    
    }
}