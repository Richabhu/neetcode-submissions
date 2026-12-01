class Solution {
    public int search(int[] arr, int target) {
        
        int low = 0, high = arr.length - 1;
        int res = -1;
        while(low <= high) {

            // [3,4,5,6,1,2]
            // 6 2 1

            int mid = low + (high - low)/2;
            if(arr[mid] == target)
                return mid;

            if(arr[mid] >= arr[low] ) { // left sorted
                if(target < arr[mid] && target >= arr[low])
                    high = mid -1 ;
                else
                    low = mid + 1;
            } 

            else { // right sorted
                 if(target > arr[mid] && target <= arr[high]) // 8014567  , 6
                    low = mid+ 1;
                else
                    high = mid - 1;
            }
                
        }
        return res;
    }
}
