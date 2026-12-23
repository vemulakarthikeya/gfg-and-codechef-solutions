class Solution {
    public void rotate(int[] arr) {
        // code here
        int start = 0,end = arr.length - 1;
        while(end > start){
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
        }
    }
}