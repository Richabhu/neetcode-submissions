/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */


/*

[2,4,5,2,1]
l = 0
h = 4
m = 2

if(arr[mid] > arr[low] && arr[mid] < arr[high].  
 arr[mid] > arr[mid -1] && arr[mid] <arr[mid+1]
    ) {
    // possibility of pivot

    return mid -> pivot:

    

} else if(arr[mid] < arr[mid+1] && arr[mid -1] < arr[mid]) {
    l = mi + 1;
} else
    h = mid -1;


1,2,3,4,2,1 



[1,2,3,4,5,3,1]
l =0, h=6
mid = 3

l = 4, h = 4
m = 5

arr[mid] < arr[mid +1]
    l = m + 1
arr[mid] > arr[mid - 1]
    l = m + 1




*/


class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int length = mountainArr.length();

        int low = 0, high = length - 1;
       

        int pivot = 0;
        while(low <= high) {
             int lowEle = mountainArr.get(low);
        int highEle = mountainArr.get(high);

            // System.out.println (low +" " + high);
            int mid = low + (high - low) / 2;
            //[1,2,3,4,5,3,1]
            if(mid - 1>=0 && mid + 1 <= length - 1 &&

            mountainArr.get(mid) >= lowEle && 
            mountainArr.get(mid) >= highEle && 
            mountainArr.get(mid) > mountainArr.get(mid - 1) && 
            mountainArr.get(mid) > mountainArr.get(mid + 1) 
            ){
                pivot = mid ;
                break;

            } else if(mid + 1 <= length - 1 && mountainArr.get(mid)  <= mountainArr.get(mid+1))
                    low = mid + 1;
            else if(mid - 1 >=0 && mountainArr.get(mid - 1) <= mountainArr.get(mid))
                    low = mid + 1;
            else
                    high = mid - 1;

        }
        // System.out.println(pivot);
        int ind1 = increaseBST(mountainArr, 0, pivot, target);
        int ind2 = decreaseBST(mountainArr, pivot+1, length - 1,target);

        int res = Math.min(ind1, ind2);

        return (res == Integer.MAX_VALUE) ? -1 : res;
        
    }

    int increaseBST(MountainArray mountainArr, int low, int high, int target) { 

        while(low <= high) {
            int mid = low + (high - low) / 2;
        int midEle = mountainArr.get(mid);
        if(midEle == target) { 
            // while( mid - 1 >= 0 && mountainArr.get(mid-1) == target ) {
            //     mid = mid - 1;  
            // }          
            return mid;
        }
            
        if(midEle > target)
                high = mid - 1;
        else 
                low = mid + 1;
        }
        
        return Integer.MAX_VALUE;
    }

    int decreaseBST(MountainArray mountainArr, int low, int high, int target) { 

        while(low <= high) {
            int mid = low + (high - low) / 2;
        int midEle = mountainArr.get(mid);
        if(midEle == target) {
            //  while( mid - 1 >= 0 && mountainArr.get(mid-1) == target ) {
            //     mid = mid - 1;  
            // }          
            return mid;
        }
            
        if(midEle < target)
                high = mid - 1;
        else 
                low = mid + 1;
        }
        
        return Integer.MAX_VALUE;
    }
}