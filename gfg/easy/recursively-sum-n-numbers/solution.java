class Solution {
    public int recursiveSum(int n) {
        // code here
        int sum = 0;
        while(n >= 1){
            sum = sum + n;
            n--;
        }
        return sum;
    }
}