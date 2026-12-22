class Solution {

    private void swap(int n1, int n2, int[] arr){
        int temp = arr[n1];
        arr[n1] = arr[n2];
        arr[n2] = temp;
    }

    public void sortColors(int[] arr) {
        int n = arr.length;
        int low = 0, high = n-1, mid = 0;

        while(mid <= high){
            if(arr[mid] == 0){
               swap(mid,low,arr);
                low++;
                mid++;
            }
            else if( arr[mid] == 2){
                swap(mid,high,arr);
                high--;
            }
            else mid++;
        }
    }


}