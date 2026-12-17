class Solution {
    public boolean isStrong(int n) {
        // code here
        int rem = 0,fact = 1,sum = 0,org = n;
        while(n>0){
            rem = n % 10;
            for(int i = rem ; i > 0 ; i--){
             fact = fact * i;   
            }
            n = n / 10;
            sum = sum + fact;
            fact = 1;
        }
        if(org == sum){
            return true;
        }
        else{
            return false;
        }
    }
}