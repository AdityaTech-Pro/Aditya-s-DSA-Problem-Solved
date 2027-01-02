class Solution {
    public int secondHighest(String s) {
        int len=s.length();
        ArrayList<Integer> nums=new ArrayList<>();
        //int n=0;
        for(int i=0; i<len; i++){
            if(Character.isDigit(s.charAt(i))){
                int num=s.charAt(i) - '0';
                if(!nums.contains(num)){
                    nums.add(num);
                   // n++;
                }
            }
        }
        int n=nums.size();
        Collections.sort(nums);
        if(n>=2){
            return nums.get(n-2);
        }
        return -1;
    }
}