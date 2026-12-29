class Solution {
    public int lengthOfLongestSubstring(String s) {
        int count=0;
        int n=s.length();
        int idx=0;
        int ans=0;
        HashSet<Character> set=new HashSet<>();
        //HashMap<Integer,
        while(ans<n){
            char c=s.charAt(idx);
            if(!set.contains(c)){
                set.add(c);
                count++;
            }else{
                ans=Math.max(ans,count);
                count=1;
                set.empty();
            }
            idx++;
        }
        return ans;
    }
}