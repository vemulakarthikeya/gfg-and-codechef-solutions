class Solution {
    public boolean checkSpy(int n) {
        // code here
        int sum = 0,product = 1,rem = 0;
        while(n > 0){
            rem = n % 10;
            sum = sum + rem;
            product = product * rem;
            n = n/10;
        }
        if(sum == product){
            return true;
        }
        else{
            return false;
        }
    }
}
