class Solution {
    static int countSquares(int n) {
        // code here
        int count = 0;
        for(int i = 1 ; i < Math.sqrt(n) ; i++){
           if(Math.pow(i,2) < n){
               count++;
           } 
        }
        return count;
    }
}