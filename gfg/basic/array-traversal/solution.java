class Solution {
    public void arrayTraversal(int[] arr) {
        // code here
        for(int i = 0 ; i <= arr.length-1 ; i++){
            System.out.print(arr[i]);
            if(i <= arr.length-1){
                System.out.print(" ");
            }
        }
    }
}
