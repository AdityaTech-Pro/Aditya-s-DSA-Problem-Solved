class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min=1;
        int max=Arrays.stream(piles).max().getAsInt();
        int n=piles.length;
        if(n==h){
            return max;
        }
        
        int ans=max;
        while(min<=max){
            int speed=min + (max-min)/2;
            long time=0;
            for(int p:piles){
                if(p%speed == 0){
                    time+= p/speed;
                }
                else{
                     time+=(p/speed) + 1;
                }
            }
            
            if(time<=h){
                ans=speed;
                max=speed-1;
            }else{
                min=speed+1;
            }

        }
        return ans;
    }
}