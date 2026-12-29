class Solution {
    public int lengthOfLongestSubstring(String s) {
        int count=0;
        int n=s.length();
        int idx=0;
        int ans=0;
        HashSet<Character> set=new HashSet<>();
        HashMap<Character,Integer>map=new HashMap<>();
        while(idx<n){
            char c=s.charAt(idx);
            if(!set.contains(c)){
                map.put(c,idx);
                set.add(c);
                count++;
            }else{
                count=0;
                set.clear();
                idx=map.get(c);
            }
            ans=Math.max(ans,count);
            idx++;
        }
        return ans;
    }
}