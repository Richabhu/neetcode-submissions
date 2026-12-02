class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int []res = new int[nums.length - k+1];

        LinkedList<Integer> list = new LinkedList<>();
        

        for(int i = 0; i<nums.length; i++) {

            
            
            while(list.size() >= 1 && list.get(0) <= i - k) {
                list.remove(0);
            }
     
            while(list.size() >= 1 && nums[list.get(list.size() - 1)] <= nums[i]) {
                list.remove(list.size() - 1);
            } 
            list.add(i);
            if(i >=k-1 )
                res[i-k+1] = nums[list.get(0)];

        }
        
    
    return res;
}
}
