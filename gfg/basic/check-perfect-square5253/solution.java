class Solution {
    public boolean isPerfectSquare(int n) {
        // code here
        int num = (int)Math.sqrt(n);
        if(num * num == n){
            return true;
        }else{
            return false;
        }
    }
}