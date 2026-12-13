class Solution {
    static int numOfPerfectSquares(int a, int b) {
        // code here
        int count = 0;
        for(int i = a ; i <= b ; i++){
            int root = (int)Math.sqrt(i);
            if(root * root == i){
                count++;
            }
        }
        return count;
    }
};