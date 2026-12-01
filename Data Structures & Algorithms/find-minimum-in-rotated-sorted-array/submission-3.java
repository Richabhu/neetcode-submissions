class Solution {
    public int findMin(int[] nums) {

       
        // 0 1 2 3 4 5
        // 1 2 3 4 5 0
        // 2 3 4 5 0 1
        // 3 4 5 0 1 2
        // 4 5 0 1 2 3
        // 5 0 1 2 3 4 


        if(nums.length == 1)
            return nums[0];

        int low = 0, high = nums.length - 1;
        int min = Integer.MAX_VALUE;

        while(low <= high) {
            int mid = low + (high-low)/2;
            min = Math.min(min, nums[mid]);
            
            if(nums[mid] >= nums[low]) {
                min = Math.min(min, nums[low]);
                low = mid + 1;
            } else
                high = mid - 1;
        }
        return min;
    }

    
}
