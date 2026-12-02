class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int []res = new int[nums.length - k+1];

        LinkedList<Integer> list = new LinkedList<>();
        list.add(0); // 1
        for(int i = 1; i<k; i++) {
          // F -> max, B -> small 
            // System.out.println(list);
            while(list.size() >= 1 && nums[list.get(list.size() - 1)] <= nums[i]) {
                list.remove(list.size() - 1);
            } 
            list.add(i);

        }

        res[0] = nums[list.get(0)];


        for(int i = k; i<nums.length; i++) {
            
            while(list.size() >= 1 && list.get(0) <= i - k) {
                list.remove(0);
            }
     
            while(list.size() >= 1 && nums[list.get(list.size() - 1)] <= nums[i]) {
                list.remove(list.size() - 1);
            } 
            list.add(i);
            
            res[i-k+1] = nums[list.get(0)];

        }
        
    
    return res;
}
}
