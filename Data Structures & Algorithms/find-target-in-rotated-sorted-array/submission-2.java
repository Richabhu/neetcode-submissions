class Solution {
    public int search(int[] nums, int target) {
        
        int pivot = findPivot(nums);
        int resFirstHalf = search(nums, 0, pivot-1, target);
        if(resFirstHalf == -1)
            return search(nums, pivot , nums.length - 1, target);
        return resFirstHalf;
    }
    public int findPivot(int nums[]) {
        int low = 0;
        int high = nums.length-1;
        while(low < high) {
            int mid = low + (high - low)/2;
           
            if(nums[mid] > nums[high])
                low = mid + 1;
            else
                high = mid ;
        }
       
        return low ;
    }

    public int search(int arr[], int low, int high, int target) {
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(arr[mid] == target)
                return mid;
            if(arr[mid] > target) {
                high = mid - 1;
            } else
                low = mid+1;
        }
        return -1;
    }
}
