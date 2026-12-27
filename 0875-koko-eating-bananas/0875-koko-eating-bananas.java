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
                if((double)((double)p/speed - (int)p/speed) > 0 ){
                    time+=(p/speed) + 1;
                }
                else{
                    time+=p/speed;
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