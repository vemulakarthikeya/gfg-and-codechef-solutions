class Solution {
    public void printHalfStar(int n) {
        // code here
        //first half
        for(int i = 1 ; i<= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        //second half
        for(int i = n-1 ; i>= 1 ; i--){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}