class Solution {
    public boolean checkElements(int start, int end, int[] arr) {
        // code here
        int count = 0,total = (end - start) + 1;
        for(int i = 0 ; i <= arr.length - 1 ; i++){
            if(arr[i] >= start && arr[i] <= end){
                count++;
            }
            if(count == total){
                return true;
            }
        }
        return false;
    }
}