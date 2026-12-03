class Solution {
    public int splitArray(int[] nums, int k) {
        /*
            l = 1
            max= 22

            mid = 11 
            l = 12
            h = 22
            m = 17
            

            min = 17

            low = 12
            h = 16
            mid = 14
            l = 15
            h = 16
            m = 15
            l = 16 , m= 16
            min = 16
            h =15

            2,4,10,1,5
            max = 
        */
        int maxEle = getMax(nums);
        int l = maxEle;
        int h = sumOfArray(nums); // 11
        int min = h; // 5
        

        while(l <= h) {
            int mid = l + (h - l) / 2; //5
            // if(mid < maxEle)
            // {
            //     l++;
            //     continue;
            // }
            int partition = getPartition(nums, mid);
            
            if(partition <= k) {
                h = mid - 1;
                min = Math.min(min, mid);
            } else
                l = mid + 1;
        }
        return min;
    }

    int getPartition(int nums[], int maxSum) { //5
        
        int c = 0;
        int i = 0;
        int s = 0;

        while(i<nums.length) {

            if(i < nums.length && s + nums[i] <= maxSum ) {
                s += nums[i]; //
                
            } else {
                s = nums[i];
                c++;
            }
            i++;
        }
        if(s > 0)
            c++;
        return c;
    }

    int sumOfArray(int nums[]) {
        int s = 0;
        for(int ele: nums)
            s+=ele;
        return s;
    }

    int getMax(int nums[]) {
        int max = Integer.MIN_VALUE;
        for(int ele:nums) 
            max = Math.max(max, ele);
        return max;
    }
}