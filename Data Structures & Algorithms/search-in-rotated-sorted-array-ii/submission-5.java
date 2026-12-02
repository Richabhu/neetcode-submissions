class Solution {
    public boolean search(int[] nums, int target) {
        /*
            1 2 2 3 4 4 5 6
            2 2 3 4 4 5 6 1
            2 3 4 4 5 6 1 2
            3 4 4 5 6 1 2 2
            4 4 5 6 1 2 2 3
            4 5 6 1 2 2 3 4
            5 6 1 2 2 3 4 4 
            6 1 2 2 3 4 4 5
            1 2 2 3 4 4 5 6


            l = 0, h = 7


        */

        int low = 0, high = nums.length - 1;
        while(low<=high) {
            int mid = low + (high - low)/2;
            if(nums[mid] == target)
                return true;

            if(nums[low] == nums[mid])
                low++;

            else if(nums[high] == nums[mid])
                high--;


            else if(nums[mid] > nums[low]) {
                if(target >= nums[low] && target < nums[mid]) 
                    high = mid - 1;
                else
                    low = mid + 1;
            } else { // right sorted
                if(target > nums[mid] && target <= nums[high]) {
                    low = mid + 1;
                } else
                    high = mid - 1;
            }
        }
        return false;
    }
}