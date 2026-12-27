class Solution {
    public String trafficSignal(int timer) {

        // tc: O(1);
       if(timer == 0){
        return "Green";
       }
       else if( timer == 30){
        return "Orange";
       }
       else if( timer > 30 && timer <= 90){
        return "Red";
       }else{
        return "Invalid";
       }
        
    }
}

// class Solution {
//     public String trafficSignal(int timer) {

//         // tc: O(n);
//         String[] dp = new String[1001];

//         dp[0] = "Green";
//         dp[1] = "Invalid";
//         dp[30] = "Orange";
//         dp[31] = "Red";
//         dp[91] = "Invalid";

//         for (int c = 1; c <= timer; c++) {
//             if (dp[c] != null) continue;
//             // Groundbreaking transition
//             dp[c] = dp[c - 1];
//         }
//         return dp[timer];

        
//     }
// }
