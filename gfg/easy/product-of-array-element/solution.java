class Solution {
    public int product(int arr[]) {
        // code here
        long product = 1;
        for(int i = 0 ; i < arr.length ; i++){
            product = (product * arr[i]) % 1000000007;
        }
        return (int)product;
    }
}