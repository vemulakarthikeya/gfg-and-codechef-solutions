class Solution {
    void selectionSort(int[] arr) {
        // code here
        for(int i = 0 ; i<=arr.length - 2 ; i++){   //no of turns
            int minval = i;          //let assume it as the minimum value
            for(int j = i+1 ; j <= arr.length - 1 ; j++){
                if(arr[minval] > arr[j]){
                    minval = j;
                }
            }
        //swap
        int temp = arr[minval];
        arr[minval] = arr[i];
        arr[i] = temp;
        }
    }
}