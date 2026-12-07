class Solution {
    public void printDiamond(int n) {
        // code here
        
        //first half
        for(int i = 1 ; i <= n ; i++){
            //for spaces
            for(int j = 1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            //for stars
            for(int k = 1 ; k<=i ; k++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        //second half
        //first half
        for(int i = n ; i >= 1 ; i--){
            //for spaces
            for(int j = n ; j > i ; j--){
                System.out.print(" ");
            }
            //for stars
            for(int k = 1 ; k<=i ; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}