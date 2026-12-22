class Solution {
    public int minDeletion(String s, int k) {
        int[] fre= new int[26];
        
        for(char c:s.toCharArray()){
            fre[c-'a'] = fre[c-'a']  + 1;
        }
        int distict=0;
        for(int i=0; i<26; i++){
            if(fre[i]>0){
                distict++;
            }
        }
        int remove=0;
        while(distict > k){
            int min=Integer.MAX_VALUE;
            int idx=0;
            for(int i=0; i<26; i++){
                if(fre[i]>0){
                    min=Math.min(min,fre[i]);
                    if(min==fre[i]){
                        idx=i;
                    }
                }
            }
            remove+=min;
            fre[idx]=0;
            distict--;
            
        }
        return remove;
        
        
    }
}