class Solution {
    public int sumofodd(int n) {
        // code here
        int count = 0;
        for(int i = 1 ; i <= n*2 ; i++){
            if(i % 2 == 0){
            }else{
                count = count + (i * i);
            }
        }
        return count;
    }
};