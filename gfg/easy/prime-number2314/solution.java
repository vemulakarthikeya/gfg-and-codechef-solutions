class Solution {
    static boolean isPrime(int n) {
        // code here
        boolean stat = true;
        if(n <= 1){
            stat = false;
        }
        for(int i = 2 ; i<n ; i++){
            if(n % i == 0){
                stat = false;
            }
        }
        return stat;
    }
}